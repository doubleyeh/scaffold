<template>
  <div class="system-user-dialog-container">
    <el-dialog
      :title="state.dialog.title"
      v-model="state.dialog.isShowDialog"
      width="769px"
      @close="closeDialog(userDialogFormRef)"
    >
      <el-form
        ref="userDialogFormRef"
        :rules="rules"
        :model="state.ruleForm"
        size="default"
        label-width="90px"
        :validate-on-rule-change="true"
        :status-icon="true"
        :inline-message="true"
      >
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="账户名称" required prop="userName">
              <el-input
                v-model="state.ruleForm.userName"
                :disabled="state.ruleForm.id != 0"
                placeholder="请输入账户名称"
                clearable
              ></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="账户密码" :required="state.dialog.type == 'add'" prop="password">
              <el-input
                v-model="state.ruleForm.password"
                placeholder="请输入账号密码"
                type="password"
                clearable
              ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="部门" required>
              <el-tree-select
                v-model="state.ruleForm.dept.id"
                :data="state.deptData"
                :props="{ checkStrictly: true, value: 'id', label: 'name' }"
                check-strictly
                value-key="id"
                node-key="id"
                default-expand-all
                :render-after-expand="false"
                highlight-current
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="手机号" required prop="phone">
              <el-input v-model="state.ruleForm.phone" placeholder="请输入手机号" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户昵称" required prop="nickName">
              <el-input v-model="state.ruleForm.nickName" placeholder="请输入用户昵称" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="性别">
              <el-radio-group v-model="state.ruleForm.gender">
                <el-radio :label="1">男</el-radio>
                <el-radio :label="2">女</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户状态">
              <el-radio-group v-model="state.ruleForm.state">
                <el-radio :label="1">正常</el-radio>
                <el-radio :label="0">禁用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="关联角色" required prop="roleIds">
              <el-select
                v-model="state.ruleForm.roleIds"
                placeholder="请选择"
                multiple
                filterable
                clearable
                class="w100"
              >
                <el-option
                  v-for="(item, idx) in state.roleData"
                  :key="idx"
                  :label="item.label"
                  :value="item.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel(userDialogFormRef)" size="default">取 消</el-button>
          <el-button type="primary" @click="onSubmit(userDialogFormRef)" size="default" :loading="state.loading">{{
            state.dialog.submitTxt
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemUserDialog">
import { ElMessage, FormInstance, FormRules } from 'element-plus';
import { nextTick, onMounted, reactive, ref } from 'vue';
import { deptApi } from '/@/api/dept/index';
import { userApi } from '/@/api/user/index';
import { Md5 } from 'ts-md5/dist/md5';
import { roleApi } from '/@/api/role/index';
import { transToOptions } from '/@/utils/arrayOperation';

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

const rules = reactive<FormRules>({
  userName: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 4, message: '用户名至少4个字符', trigger: 'blur' },
  ],
  password: [{ required: true, message: '请输入用户密码', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入用户手机号', trigger: 'blur' }],
  nickName: [{ required: true, message: '请输入用户昵称', trigger: 'blur' }],
  roleIds: [{ required: true, message: '请选择关联角色', trigger: 'blur' }],
});

// 定义变量内容
const userDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    id: 0,
    referrerId: '',
    userType: 0,
    userName: '', // 账户名称
    nickName: '', // 用户昵称
    roleIds: [], // 关联角色
    roles: [] as any[],
    dept: {} as DeptTreeType,
    phone: '', // 手机号
    gender: 1, // 性别
    password: '', // 账户密码
    state: 1, // 用户状态
  },
  deptData: [] as DeptTreeType[], // 部门数据
  roleData: [] as any[], //角色数据
  loading: false,
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (type: string, row: RowUserType) => {
  getDeptData();
  state.dialog.type = type;
  if (type === 'edit') {
    userApi()
      .detail(row.id)
      .then((res: any) => {
        if (res.code == 0) {
          const user = res.body;
          user.roleIds = user.roles && user.roles.length > 0 ? user.roles.map((x: any) => x.id) : [];
          state.ruleForm = user;
          state.dialog.title = '修改用户';
          state.dialog.submitTxt = '修 改';
          state.dialog.isShowDialog = true;
          nextTick(() => {
            userDialogFormRef.value.clearValidate();
          });
        }
      });
  } else {
    state.dialog.title = '新增用户';
    state.dialog.submitTxt = '新 增';
    state.dialog.isShowDialog = true;

    // 清空表单，此项需加表单验证才能使用
    nextTick(() => {
      userDialogFormRef.value.resetFields();
      state.ruleForm = JSON.parse(JSON.stringify(initData.value));
    });
  }
};
// 关闭弹窗
const closeDialog = (formEl: FormInstance | undefined) => {
  if (formEl) {
    formEl.resetFields();
    state.ruleForm = JSON.parse(JSON.stringify(initData.value));
  }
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
      const roles = [] as any[];
      state.ruleForm.roleIds.forEach((e) => {
        roles.push({ id: e });
      });

      if (state.dialog.type === 'add') {
        const addData = Object.assign({}, state.ruleForm);
        if (!addData.dept || !addData.dept.id) {
          ElMessage.error('请选择所属部门');
          return;
        }

        addData.password = Md5.hashStr(addData.password);
        addData.roles = roles;
        state.loading = true;
        userApi()
          .create(addData)
          .then((res: any) => {
            if (res.code == 0) {
              ElMessage.success('新增用户成功');
              closeDialog(formEl);
              emit('refresh');
            }
            state.loading = false;
          })
          .catch(() => {
            state.loading = false;
          });
      } else {
        const postData = Object.assign({}, state.ruleForm);
        if (!postData.dept || !postData.dept.id) {
          ElMessage.error('请选择所属部门');
          return;
        }

        if (!postData.password) {
          postData.password = Md5.hashStr(postData.password);
        }
        postData.roles = roles;
        state.loading = true;
        userApi()
          .update(postData)
          .then((res: any) => {
            if (res.code == 0) {
              ElMessage.success('更新用户成功');
              closeDialog(formEl);
              emit('refresh');
            }
            state.loading = false;
          })
          .catch(() => {
            state.loading = false;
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
      if (res.code == 0) {
        state.deptData = res.body;
      }
    });
};

const getRoleData = () => {
  roleApi()
    .listRoleOptions()
    .then((res: any) => {
      if (res.code == 0) {
        transToOptions(res.body, 'id', 'roleName');
        state.roleData = res.body;
      }
    });
};

const initData = ref({} as any);
const inited = ref(false);
onMounted(() => {
  if (!inited.value) {
    inited.value = true;
    initData.value = JSON.parse(JSON.stringify(state.ruleForm));
  }
  getRoleData();
});

// 暴露变量
defineExpose({
  openDialog,
});
</script>
