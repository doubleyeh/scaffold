<template>
  <pro-table
    ref="table"
    title="列表"
    :request="getList"
    :columns="columns"
    :search="searchConfig"
    :pagination="paginationConfig"
    @selectionChange="handleSelectionChange"
  >
    <!-- 工具栏 -->
    <template #toolbar>
      <el-button type="primary" icon="el-icon-delete" @click="batchDelete"> 批量删除 </el-button>
      <el-button type="primary" icon="el-icon-plus" @click="$router.push('/test/add')"> 添加一条 </el-button>
      <el-button type="primary" icon="el-icon-refresh" @click="refresh"> 刷新 </el-button>
    </template>
    <template #operate="scope">
      <el-button size="mini" type="primary" @click="$router.push(`/test/edit/${scope.row.id}`)"> 编辑 </el-button>
      <el-button size="mini" type="danger">删除</el-button>
    </template>
  </pro-table>
</template>

<script>
import { defineComponent, reactive, ref, toRefs } from 'vue';
import { GetRoleList } from '@/api/sys/role';

export default defineComponent({
  name: 'roleList',
  setup() {
    const state = reactive({
      // 表格列配置，大部分属性跟el-table-column配置一样
      columns: [
        { type: 'selection' },
        { label: '序号', type: 'index' },
        { label: '角色名称', prop: 'roleName', sortable: true, width: 180 },
        { label: '状态', prop: 'disabled' },
        {
          label: '操作',
          width: 180,
          align: 'center',
          tdSlot: 'operate', // 自定义单元格内容的插槽名称
        },
      ],
      // 搜索配置
      searchConfig: {
        labelWidth: '90px', // 必须带上单位
        inputWidth: '360px', // 必须带上单位
        fields: [
          {
            type: 'text',
            label: '角色名称',
            name: 'roleName',
            defaultValue: '',
          },
          {
            label: '状态',
            name: 'disabled',
            type: 'select',
            defaultValue: 1,
            options: [
              {
                name: '禁用',
                value: true,
              },
              {
                name: '正常',
                value: false,
              },
            ],
          },
        ],
      },
      // 分页配置
      paginationConfig: {
        layout: 'total, prev, pager, next, sizes', // 分页组件显示哪些功能
        pageSize: 5, // 每页条数
        pageSizes: [5, 10, 20, 50],
        style: { textAlign: 'left' },
      },
      selectedItems: [],
      batchDelete() {
        console.log(state.selectedItems);
      },
      // 选择
      handleSelectionChange(arr) {
        state.selectedItems = arr;
      },
      // 请求函数
      async getList(params) {
        // params是从组件接收的，包含分页和搜索字段。
        const { data } = await GetRoleList(params);

        // 必须要返回一个对象，包含data数组和total总数
        return {
          data: data.list,
          total: +data.total,
        };
      },
    });
    const table = ref(null);
    const refresh = () => {
      table.value.refresh();
    };

    return { ...toRefs(state), refresh, table };
  },
});
</script>
