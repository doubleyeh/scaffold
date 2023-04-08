<template>
  <div class="system-dept-dialog-container">
    <el-dialog
      :title="state.dialog.title"
      v-model="state.dialog.isShowDialog"
      width="769px"
      @close="closeDialog(deptDialogFormRef)"
    >
      <el-form
        ref="deptDialogFormRef"
        :rules="rules"
        :model="state.ruleForm"
        size="default"
        label-width="90px"
        :validate-on-rule-change="true"
        :status-icon="true"
        :inline-message="true"
      >
        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="上级部门" prop="parentId" required>
              <el-tree-select
                v-model="state.ruleForm.parentId"
                :data="state.deptData"
                check-strictly
                default-expand-all
                highlight-current
                :render-after-expand="false"
                :default-expand-keys="state.treeDefaultKeys"
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="部门名称" prop="name" required>
              <el-input v-model="state.ruleForm.name" placeholder="请输入部门名称" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="排序" prop="sort" required>
              <el-input-number
                v-model="state.ruleForm.sort"
                :min="0"
                :max="999"
                controls-position="right"
                placeholder="请输入排序"
                class="w100"
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="部门状态" prop="state" required>
              <el-switch v-model="state.ruleForm.state" inline-prompt active-text="启" inactive-text="禁"></el-switch>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel(deptDialogFormRef)" size="default">取 消</el-button>
          <el-button type="primary" @click="onSubmit(deptDialogFormRef)" size="default">{{
            state.dialog.submitTxt
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemDeptDialog">
import { ElMessage, FormInstance, FormRules } from 'element-plus';
import { nextTick, onMounted, reactive, ref } from 'vue';
import { deptApi } from '/@/api/dept/index';
import { transToOptions } from '/@/utils/arrayOperation';

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

const rules = reactive<FormRules>({
  parentId: [{ required: true, message: '请选择上级部门', trigger: 'blur' }],
  name: [{ required: true, message: '请输入部门名称', trigger: 'blur' }],
});

// 定义变量内容
const deptDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    parentId: '0',
    name: '', // 部门名称
    sort: 0, // 排序
    state: true, // 部门状态
  },
  deptData: [] as any[], // 部门数据
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  treeDefaultKeys: [] as string[],
});

// 打开弹窗
const openDialog = (type: string, row: RowDeptType) => {
  state.dialog.type = type;
  if (deptDialogFormRef.value) {
    deptDialogFormRef.value.clearValidate();
  }
  if (type === 'edit') {
    deptApi()
      .detail(row.id)
      .then((res: any) => {
        let dept = res.body;
        dept.parentId = dept.parentId + '';
        nextTick(() => {
          state.ruleForm = dept;
        });

        state.dialog.title = '修改部门';
        state.dialog.submitTxt = '修 改';
        state.dialog.isShowDialog = true;
      });
  } else {
    state.dialog.title = '新增部门';
    state.dialog.submitTxt = '新 增';
    state.dialog.isShowDialog = true;
    // 清空表单，此项需加表单验证才能使用
    nextTick(() => {
      deptDialogFormRef.value.resetFields();
      state.ruleForm = JSON.parse(JSON.stringify(initData.value));
      if (row.id) {
        state.ruleForm.parentId = row.id + '';
      }
    });
  }
};
// 关闭弹窗
const closeDialog = (formEl: FormInstance | undefined) => {
  if (formEl) {
    formEl.resetFields();
  }
  state.ruleForm = JSON.parse(JSON.stringify(initData.value));
  state.dialog.isShowDialog = false;
};
// 取消
const onCancel = (formEl: FormInstance | undefined) => {
  closeDialog(formEl);
};
// 提交
const onSubmit = (formEl: FormInstance | undefined) => {
  if (!formEl) {
    return;
  }
  formEl.validate((valid: boolean) => {
    if (valid) {
      if (state.dialog.type === 'add') {
        deptApi()
          .create(state.ruleForm)
          .then(() => {
            ElMessage.success('新增成功');
            emit('refresh');
            closeDialog(formEl); // 关闭弹窗
          });
      } else if (state.dialog.type === 'edit') {
        deptApi()
          .update(state.ruleForm)
          .then(() => {
            ElMessage.success('更新成功');
            emit('refresh');
            closeDialog(formEl); // 关闭弹窗
          });
      }
    }
  });
};
// 初始化部门数据
const getDeptData = () => {
  deptApi()
    .searchPage({})
    .then((res: any) => {
      transToOptions(res.body, 'id', 'name');
      state.deptData = [
        {
          value: '0',
          label: '顶级部门',
          children: res.body,
        },
      ];
    })
    .catch(() => {
      state.deptData = [
        {
          value: '0',
          label: '顶级部门',
          children: [],
        },
      ];
    });
};

const initData = ref({} as any);
const inited = ref(false);
onMounted(async () => {
  if (!inited.value) {
    inited.value = true;
    initData.value = JSON.parse(JSON.stringify(state.ruleForm));
  }
  await getDeptData();
});

// 暴露变量
defineExpose({
  openDialog,
});
</script>
