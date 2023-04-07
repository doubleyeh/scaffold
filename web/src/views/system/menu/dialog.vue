<template>
  <div class="system-menu-dialog-container">
    <el-dialog
      :title="state.dialog.title"
      v-model="state.dialog.isShowDialog"
      width="769px"
      @close="closeDialog(menuDialogFormRef)"
    >
      <el-form
        ref="menuDialogFormRef"
        :rules="state.rules"
        :model="state.ruleForm"
        size="default"
        label-width="80px"
        :validate-on-rule-change="true"
        :status-icon="true"
        :inline-message="true"
      >
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="上级菜单" prop="parentId" required>
              <el-tree-select
                ref="menuTreeSelect"
                v-model="state.ruleForm.parentId"
                :data="state.menuList"
                check-strictly
                default-expand-all
                highlight-current
                :render-after-expand="false"
                :default-expand-keys="state.treeDefaultKeys"
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="菜单类型" prop="type" required>
              <el-radio-group v-model="state.ruleForm.type">
                <el-radio :label="1">菜单</el-radio>
                <el-radio :label="2">按钮</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="菜单名称" prop="name" required>
              <el-input v-model="state.ruleForm.name" placeholder="菜单名称" clearable></el-input>
            </el-form-item>
          </el-col>
          <template v-if="state.ruleForm.type === 1">
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="路由名称" prop="routerName" required>
                <el-input v-model="state.ruleForm.routerName" placeholder="路由中的 name 值" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="路由路径" prop="routerPath" required>
                <el-input v-model="state.ruleForm.routerPath" placeholder="路由中的 path 值" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="重定向" prop="redirect">
                <el-input v-model="state.ruleForm.redirect" placeholder="请输入路由重定向" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="菜单图标" prop="icon" required>
                <IconSelector placeholder="请输入菜单图标" v-model="state.ruleForm.icon" />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="组件路径" prop="component" required>
                <el-input v-model="state.ruleForm.component" placeholder="组件路径" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="链接地址" prop="link">
                <el-input
                  v-model="state.ruleForm.link"
                  placeholder="外链/内嵌时链接地址（http:xxx.com）"
                  clearable
                  :disabled="!state.ruleForm.link"
                >
                </el-input>
              </el-form-item>
            </el-col>
          </template>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="权限标识" prop="permission" required>
              <el-input v-model="state.ruleForm.permission" placeholder="权限标识" clearable> </el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="菜单排序" prop="sort">
              <el-input-number
                v-model="state.ruleForm.sort"
                controls-position="right"
                placeholder="请输入排序"
                class="w100"
              />
            </el-form-item>
          </el-col>
          <template v-if="state.ruleForm.type === 1">
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="是否隐藏" prop="hide">
                <el-radio-group v-model="state.ruleForm.hide">
                  <el-radio :label="true">隐藏</el-radio>
                  <el-radio :label="false">不隐藏</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="页面缓存" prop="cache">
                <el-radio-group v-model="state.ruleForm.cache">
                  <el-radio :label="true">缓存</el-radio>
                  <el-radio :label="false">不缓存</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="是否固定" prop="isFixed">
                <el-radio-group v-model="state.ruleForm.isFixed">
                  <el-radio :label="true">固定</el-radio>
                  <el-radio :label="false">不固定</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="是否外链" prop="isExternalLinks">
                <el-radio-group v-model="state.ruleForm.isExternalLinks" :disabled="state.ruleForm.isEmbedded">
                  <el-radio :label="true">是</el-radio>
                  <el-radio :label="false">否</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
              <el-form-item label="是否内嵌" prop="isEmbedded">
                <el-radio-group v-model="state.ruleForm.isEmbedded" @change="onSelectIframeChange">
                  <el-radio :label="true">是</el-radio>
                  <el-radio :label="false">否</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </template>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel(menuDialogFormRef)" size="default">取 消</el-button>
          <el-button type="primary" @click="onSubmit(menuDialogFormRef)" size="default">{{
            state.dialog.submitTxt
          }}</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemMenuDialog">
import { defineAsyncComponent, reactive, onMounted, ref, nextTick, watch } from 'vue';
import { menuApi } from '/@/api/menu/index';
import { ElMessage, FormInstance } from 'element-plus';
import { transToOptions } from '/@/utils/arrayOperation';

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 引入组件
const IconSelector = defineAsyncComponent(() => import('/@/components/iconSelector/index.vue'));

// 定义变量内容
const menuDialogFormRef = ref();
const menuTreeSelect = ref();
const state = reactive({
  // 参数请参考 `/src/router/route.ts` 中的 `dynamicRoutes` 路由菜单格式
  ruleForm: {
    id: 0,
    parentId: '0', // 上级菜单
    type: 1, // 菜单类型
    routerName: '', // 路由名称 系统唯一 如menu
    component: '', // 组件路径
    routerPath: '', // 路由路径
    isExternalLinks: false, // 是否外链
    sort: 10, // 菜单排序
    redirect: '', // 路由重定向，有子集 children 时
    name: '', // 菜单名称
    icon: '', // 菜单图标
    hide: false, // 是否隐藏
    cache: true, // 是否缓存
    isFixed: false, // 是否固定
    link: '', // 外链/内嵌时链接地址（http:xxx.com），开启外链条件，`1、link: 链接地址不为空`
    isEmbedded: false, // 是否内嵌，开启条件，`1、isEmbedded:true 2、link：链接地址不为空`
    permission: '',
  },
  menuList: [] as any[], // 上级菜单数据
  treeDefaultKeys: [] as any[],
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  rules: {
    parentId: [{ required: true, message: '请选择上级菜单', trigger: 'blur' }],
    name: [{ required: true, message: '请输入菜单名称', trigger: 'blur' }],
    routerName: [{ required: true, message: '请输入路由名称', trigger: 'blur' }],
    routerPath: [{ required: true, message: '请输入路由路径', trigger: 'blur' }],
    component: [{ required: true, message: '请输入组件路径', trigger: 'blur' }],
    icon: [{ required: true, message: '请选择菜单图标', trigger: 'blur' }],
    permission: [{ required: true, message: '请输入权限标识', trigger: 'blur' }],
  },
});

watch(
  () => state.ruleForm.type,
  (nVal: number) => {
    if (nVal == 2) {
      state.rules.routerName?.forEach((e: any) => (e.required = false));
      state.rules.routerPath?.forEach((e: any) => (e.required = false));
      state.rules.component?.forEach((e: any) => (e.required = false));
      state.rules.icon?.forEach((e: any) => (e.required = false));
    } else {
      state.rules.routerName?.forEach((e: any) => (e.required = true));
      state.rules.routerPath?.forEach((e: any) => (e.required = true));
      state.rules.component?.forEach((e: any) => (e.required = true));
      state.rules.icon?.forEach((e: any) => (e.required = true));
    }
  },
);

//
const getMenuData = () => {
  let params = {};
  menuApi()
    .searchPage(params)
    .then((res: any) => {
      transToOptions(res.body, 'id', 'name');
      state.menuList = [
        {
          value: '0',
          label: '顶级菜单',
          children: res.body,
        },
      ];
    })
    .catch(() => {
      state.menuList = [
        {
          value: '0',
          label: '顶级菜单',
          children: [],
        },
      ];
    });
};

// 打开弹窗
const openDialog = (type: string, row?: any) => {
  state.dialog.type = type;
  if (menuDialogFormRef.value) {
    menuDialogFormRef.value.clearValidate();
  }

  if (type === 'edit') {
    state.ruleForm.parentId = row.parentId + '';
    menuApi()
      .detail(row.id)
      .then((res: any) => {
        if (res.code == 0) {
          let menu = res.body;
          menu.icon = menu.icon ? menu.icon : '';
          menu.link = menu.link ? menu.link : '';
          menu.parentId = menu.parentId + '';

          nextTick(() => {
            state.ruleForm = menu;
            addDisabled(state.menuList);
          });

          state.dialog.title = '修改菜单';
          state.dialog.submitTxt = '修 改';
          state.dialog.isShowDialog = true;
        }
      });
  } else {
    state.dialog.title = '新增菜单';
    state.dialog.submitTxt = '新 增';
    state.dialog.isShowDialog = true;

    nextTick(() => {
      menuDialogFormRef.value.resetFields();
      state.ruleForm = JSON.parse(JSON.stringify(backData.value));
      if (row.id) {
        state.ruleForm.parentId = row.id;
      }
    });
  }
};

// 关闭弹窗
const closeDialog = (formEl: FormInstance | undefined) => {
  if (formEl) {
    formEl.resetFields();
  }
  state.ruleForm = JSON.parse(JSON.stringify(backData.value));
  state.dialog.isShowDialog = false;
};
// 是否内嵌下拉改变
const onSelectIframeChange = () => {
  if (state.ruleForm.isEmbedded) state.ruleForm.isExternalLinks = true;
  else state.ruleForm.isExternalLinks = false;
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
        menuApi()
          .create(state.ruleForm)
          .then(() => {
            ElMessage.success('新增成功');
            emit('refresh');
            closeDialog(formEl); // 关闭弹窗
          });
      } else {
        menuApi()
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

const addDisabled = (list: any[]) => {
  for (let e of list) {
    if (e.id == state.ruleForm.id) {
      e.disabled = true;
    } else {
      e.disabled = false;
    }
    if (e.children && e.children.length > 0) {
      addDisabled(e.children);
    }
  }
};

const backData = ref({} as any);
const inited = ref(false);
// 页面加载时
onMounted(async () => {
  if (!inited.value) {
    inited.value = true;
    backData.value = JSON.parse(JSON.stringify(state.ruleForm));
  }
  await getMenuData();
});

// 暴露变量
defineExpose({
  openDialog,
});
</script>
