<template>
  <div class="system-role-dialog-container">
    <el-dialog
      :title="state.dialog.title"
      v-model="state.dialog.isShowDialog"
      width="769px"
      @close="closeDialog(roleDialogFormRef)"
    >
      <el-form
        ref="roleDialogFormRef"
        :model="state.ruleForm"
        size="default"
        :rules="state.rules"
        label-width="90px"
        :validate-on-rule-change="true"
        :status-icon="true"
        :inline-message="true"
      >
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="角色名称" required prop="roleName">
              <el-input v-model="state.ruleForm.roleName" placeholder="请输入角色名称" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="角色编码" required prop="code">
              <el-input v-model="state.ruleForm.code" placeholder="请输入角色编码" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="角色状态" prop="state" required>
              <el-switch v-model="state.ruleForm.state" inline-prompt active-text="启" inactive-text="禁"></el-switch>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24" :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="菜单权限" prop="menuIds" required>
              <el-tree-select
                ref="menuTreeSelect"
                v-model="state.ruleForm.menuIds"
                :data="state.menuList"
                multiple
                filterable
                clearable
                default-expand-all
                show-checkbox
                highlight-current
                :render-after-expand="false"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel(roleDialogFormRef)" size="default">取 消</el-button>
          <el-button type="primary" @click="onSubmit(roleDialogFormRef)" size="default">{{
            state.dialog.submitTxt
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import { ElMessage, FormInstance } from 'element-plus';
import { nextTick, onMounted, reactive, ref } from 'vue';
import { roleApi } from '/@/api/role/index';
import { menuApi } from '/@/api/menu/index';
import { transToOptions } from '/@/utils/arrayOperation';

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const menuTreeSelect = ref();
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    roleName: '', // 角色名称
    state: true, // 角色状态
    code: '',
    menuIds: [],
    authorities: [] as any[],
  },
  menuList: [] as any[],
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  rules: {
    roleName: [{ required: true, message: '请输入角色名称', trigger: 'blur' }],
    code: [{ required: true, message: '请输入角色编码', trigger: 'blur' }],
    menuIds: [{ required: true, message: '请选择菜单权限', trigger: 'blur' }],
  },
});

// 打开弹窗
const openDialog = (type: string, row: RowRoleType) => {
  if (roleDialogFormRef.value) {
    roleDialogFormRef.value.clearValidate();
  }
  if (type === 'edit') {
    roleApi()
      .detail(row.id)
      .then((res: any) => {
        if (res.code == 0) {
          nextTick(() => {
            res.body.menuIds =
              res.body.authorities && res.body.authorities.length > 0 ? res.body.authorities.map((x: any) => x.id) : [];
            state.ruleForm = res.body;
          });
          state.dialog.title = '修改角色';
          state.dialog.submitTxt = '修 改';
          state.dialog.isShowDialog = true;
        }
      });
  } else {
    state.dialog.title = '新增角色';
    state.dialog.submitTxt = '新 增';
    state.dialog.isShowDialog = true;
    // 清空表单，此项需加表单验证才能使用
    nextTick(() => {
      roleDialogFormRef.value.resetFields();
      state.ruleForm = JSON.parse(JSON.stringify(initData.value));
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
      let menus = [] as any[];
      state.ruleForm.menuIds.forEach((e: string) => {
        menus.push({ id: e });
      });

      const postData = Object.assign({}, state.ruleForm);
      postData.authorities = menus;

      if (state.dialog.type === 'add') {
        roleApi()
          .create(postData)
          .then((res: any) => {
            if (res.code == 0) {
              ElMessage.success('新增成功');
              emit('refresh');
              closeDialog(formEl); // 关闭弹窗
            }
          });
      } else {
        roleApi()
          .update(postData)
          .then(() => {
            ElMessage.success('更新成功');
            emit('refresh');
            closeDialog(formEl); // 关闭弹窗
          });
      }
    }
  });
};

const getMenuData = () => {
  let params = {};
  menuApi()
    .searchPage(params)
    .then((res: any) => {
      transToOptions(res.body, 'id', 'name');
      state.menuList = res.body;
    })
    .catch(() => {
      state.menuList = [];
    });
};

const inited = ref(false);
const initData = ref({} as any);
onMounted(() => {
  if (!inited.value) {
    initData.value = JSON.parse(JSON.stringify(state.ruleForm));
  }
  getMenuData();
});

// 暴露变量
defineExpose({
  openDialog,
});
</script>

<style scoped lang="scss">
.system-role-dialog-container {
  .menu-data-tree {
    width: 100%;
    border: 1px solid var(--el-border-color);
    border-radius: var(--el-input-border-radius, var(--el-border-radius-base));
    padding: 5px;
  }
  :deep(.el-select) {
    width: 100% !important;
  }
}
</style>
