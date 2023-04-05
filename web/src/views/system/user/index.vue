<template>
  <div class="system-user-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div class="system-user-search mb15 flex justify-end">
        <el-tree-select
          clearable
          filterable
          placeholder="所属部门"
          v-model="state.tableData.param.dept.id"
          :data="deptOptions"
          check-strictly
          default-expand-all
          highlight-current
          :render-after-expand="false"
        />

        <el-select v-model="state.tableData.param.state" clearable placeholder="用户类型">
          <el-option v-for="item in userStates" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-select v-model="state.tableData.param.userType" clearable placeholder="用户类型">
          <el-option v-for="item in userTypes" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-input size="default" placeholder="请输入用户名称" clearable v-model="state.tableData.param.userName">
        </el-input>
        <el-input size="default" placeholder="请输入手机号" clearable v-model="state.tableData.param.phone"> </el-input>
        <el-button size="default" type="primary" class="ml10" @click="getTableData()">
          <el-icon>
            <ele-Search />
          </el-icon>
          查询
        </el-button>
        <el-button size="default" type="success" class="ml10" @click="onOpenAddUser('add')">
          <el-icon>
            <ele-FolderAdd />
          </el-icon>
          新增用户
        </el-button>
      </div>
      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="userName" label="账户名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="nickName" label="用户昵称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="roleName" label="关联角色" width="120" show-overflow-tooltip></el-table-column>
        <el-table-column prop="deptName" label="部门" show-overflow-tooltip>
          <template #default="scope">
            {{ scope.row.dept?.name }}
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="state" label="用户状态" show-overflow-tooltip>
          <template #default="scope">
            <el-tag type="success" v-if="scope.row.state == 1">启用</el-tag>
            <el-tag type="info" v-else>禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="referrerName" label="推荐人" show-overflow-tooltip></el-table-column>
        <el-table-column prop="createdTime" label="创建时间" show-overflow-tooltip></el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" text type="primary" @click="onOpenEditUser('edit', scope.row)">修改</el-button>
            <el-button size="small" text type="primary" @click="onRowDel(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        @size-change="onHandleSizeChange"
        @current-change="onHandleCurrentChange"
        class="flex justify-end mt15"
        :pager-count="5"
        :page-sizes="[10, 20, 30]"
        v-model:current-page="state.tableData.param.pageNum"
        background
        v-model:page-size="state.tableData.param.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="state.tableData.total"
      >
      </el-pagination>
    </el-card>
    <UserDialog ref="userDialogRef" @refresh="getTableData()" />
  </div>
</template>

<script setup lang="ts" name="systemUser">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { userApi } from '/@/api/user/index';
import { deptApi } from '/@/api/dept/index';
import { transToOptions } from '/@/utils/arrayOperation';

// 引入组件
const UserDialog = defineAsyncComponent(() => import('/@/views/system/user/dialog.vue'));

const userTypes = reactive([
  { value: 0, label: '员工' },
  { value: 1, label: '客户' },
] as any[]);
const userStates = reactive([
  { value: 0, label: '禁用' },
  { value: 1, label: '正常' },
] as any[]);
const deptOptions = ref([] as any[]);

// 定义变量内容
const userDialogRef = ref();
const state = reactive<SysUserState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
      phone: '',
      userName: '',
      state: '',
      userType: '',
      sort: 'createdTime,desc',
      dept: {
        id: '',
      },
    },
  },
});

// 初始化表格数据
const getTableData = () => {
  state.tableData.loading = true;
  const params = Object.assign({}, state.tableData.param);
  userApi()
    .searchPage(params)
    .then((res: any) => {
      if (res.code == 0) {
        res.body.content.forEach((e: any) => {
          if (e.roles && e.roles.length > 0) {
            e.roleName = e.roles.map((x: any) => x.roleName).join(',');
          } else {
            e.roleName = '';
          }
        });
        state.tableData.data = res.body.content;
        state.tableData.loading = false;
      }
    })
    .catch(() => {
      state.tableData.loading = false;
    });
};
// 打开新增用户弹窗
const onOpenAddUser = (type: string) => {
  userDialogRef.value.openDialog(type);
};
// 打开修改用户弹窗
const onOpenEditUser = (type: string, row: RowUserType) => {
  userDialogRef.value.openDialog(type, row);
};
// 删除用户
const onRowDel = (row: RowUserType) => {
  ElMessageBox.confirm(`此操作将永久删除账户名称：“${row.userName}”，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  })
    .then(() => {
      getTableData();
      ElMessage.success('删除成功');
    })
    .catch(() => {});
};
// 分页改变
const onHandleSizeChange = (val: number) => {
  state.tableData.param.pageSize = val;
  getTableData();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getTableData();
};
const getDeptData = () => {
  deptApi()
    .searchPage({})
    .then((res: any) => {
      if (res.code == 0) {
        const list = res.body;
        transToOptions(list, 'id', 'name');
        deptOptions.value = list;
      }
    });
};
// 页面加载时
onMounted(() => {
  getDeptData();
  getTableData();
});
</script>

<style scoped lang="scss">
.system-user-container {
  :deep(.el-card__body) {
    display: flex;
    flex-direction: column;
    flex: 1;
    overflow: auto;
    .el-table {
      flex: 1;
    }
  }
  .system-user-search {
    .el-input,
    .el-select {
      max-width: 180px;
      padding-right: 10px;
    }
  }
}
</style>
