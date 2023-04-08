<template>
  <div class="system-user-dialog-container">
    <el-dialog
      :title="state.dialog.title"
      v-model="state.dialog.isShowDialog"
      width="450px"
      @close="closeDialog(editPwdFormRef)"
    >
      <el-form
        ref="editPwdFormRef"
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
            <el-form-item label="账户名称" prop="userName">
              <el-input v-model="state.ruleForm.userName" :disabled="true" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="旧密码" required prop="oldPassword">
              <el-input
                v-model="state.ruleForm.oldPassword"
                placeholder="请输入账号密码"
                type="password"
                clearable
              ></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="新密码" required prop="newPassword">
              <el-input
                v-model="state.ruleForm.newPassword"
                placeholder="请输入新密码"
                type="password"
                clearable
              ></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="重复密码" required prop="rePassword">
              <el-input
                v-model="state.ruleForm.rePassword"
                placeholder="请再次输入新密码"
                type="password"
                clearable
              ></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel(editPwdFormRef)" size="default">取 消</el-button>
          <el-button type="primary" @click="onSubmit(editPwdFormRef)" size="default" :loading="state.loading">{{
            state.dialog.submitTxt
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="editPwdDialog">
import { ElMessage, FormInstance, FormRules } from 'element-plus';
import { nextTick, onMounted, reactive, ref } from 'vue';
import { useLoginApi } from '/@/api/login/index';
import { Md5 } from 'ts-md5/dist/md5';
import { Session } from '/@/utils/storage';

const rules = reactive<FormRules>({
  oldPassword: [{ required: true, message: '请输入旧密码', trigger: 'blur' }],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 16, message: '密码长度在6-16字符之间', trigger: 'blur' },
  ],
  rePassword: [{ required: true, message: '请再次输入新密码', trigger: 'blur' }],
});

// 定义变量内容
const editPwdFormRef = ref();
const state = reactive({
  ruleForm: {
    userName: '',
    oldPassword: '',
    newPassword: '',
    rePassword: '',
  },
  loading: false,
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (userName: string) => {
  nextTick(() => {
    state.ruleForm.userName = userName;
  });
  state.dialog.title = '修改登录密码';
  state.dialog.submitTxt = '修改密码';
  state.dialog.isShowDialog = true;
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
      const postData = Object.assign({}, state.ruleForm);
      postData.oldPassword = Md5.hashStr(postData.oldPassword);
      postData.newPassword = Md5.hashStr(postData.newPassword);
      postData.rePassword = Md5.hashStr(postData.rePassword);
      if (postData.newPassword != postData.rePassword) {
        ElMessage.error('两次新密码不相同,请重新输入');
        return false;
      }

      useLoginApi()
        .editPwd(postData)
        .then((res: any) => {
          if (res.code == 0 && res.body) {
            ElMessage.success('修改密码成功,请重新登录');
            setTimeout(() => {
              closeDialog(formEl);
              useLoginApi().signOut({});
              Session.clear();
              window.location.href = '/login';
              state.loading = false;
            }, 1000);
          }
        })
        .catch(() => {
          state.loading = false;
        });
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
});

// 暴露变量
defineExpose({
  openDialog,
});
</script>
