<template>
	<div class="system-menu-dialog-container">
		<el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="769px">
			<el-form ref="menuDialogFormRef" :model="state.ruleForm" size="default" label-width="80px">
				<el-row :gutter="35">
					<el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
						<el-form-item label="上级菜单">
							<el-tree-select
								v-model="state.ruleForm.parentId"
								:data="state.menuList"
								:props="{ checkStrictly: true, value: 'id', label: 'name' }"
								check-strictly
								value-key="id"
								node-key="id"
								default-expand-all
								:render-after-expand="false"
								highlight-current
								:default-checked-keys="state.treeDefaultKeys"
								:default-expanded-keys="state.treeDefaultKeys"
							/>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
						<el-form-item label="菜单类型">
							<el-radio-group v-model="state.ruleForm.type">
								<el-radio :label="1">菜单</el-radio>
								<el-radio :label="2">按钮</el-radio>
							</el-radio-group>
						</el-form-item>
					</el-col>
					<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
						<el-form-item label="菜单名称">
							<el-input v-model="state.ruleForm.name" placeholder="菜单名称" clearable></el-input>
						</el-form-item>
					</el-col>
					<template v-if="state.ruleForm.type === 1">
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="路由名称">
								<el-input v-model="state.ruleForm.routerName" placeholder="路由中的 name 值" clearable></el-input>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="路由路径">
								<el-input v-model="state.ruleForm.routerPath" placeholder="路由中的 path 值" clearable></el-input>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="重定向">
								<el-input v-model="state.ruleForm.redirect" placeholder="请输入路由重定向" clearable></el-input>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="菜单图标">
								<IconSelector placeholder="请输入菜单图标" v-model="state.ruleForm.icon" />
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="组件路径">
								<el-input v-model="state.ruleForm.component" placeholder="组件路径" clearable></el-input>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="链接地址">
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
						<el-form-item label="菜单排序">
							<el-input-number v-model="state.ruleForm.sort" controls-position="right" placeholder="请输入排序" class="w100" />
						</el-form-item>
					</el-col>
					<template v-if="state.ruleForm.type === 1">
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="是否隐藏">
								<el-radio-group v-model="state.ruleForm.hide">
									<el-radio :label="true">隐藏</el-radio>
									<el-radio :label="false">不隐藏</el-radio>
								</el-radio-group>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="页面缓存">
								<el-radio-group v-model="state.ruleForm.cache">
									<el-radio :label="true">缓存</el-radio>
									<el-radio :label="false">不缓存</el-radio>
								</el-radio-group>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="是否固定">
								<el-radio-group v-model="state.ruleForm.isFixed">
									<el-radio :label="true">固定</el-radio>
									<el-radio :label="false">不固定</el-radio>
								</el-radio-group>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="是否外链">
								<el-radio-group v-model="state.ruleForm.isExternalLinks" :disabled="state.ruleForm.isEmbedded">
									<el-radio :label="true">是</el-radio>
									<el-radio :label="false">否</el-radio>
								</el-radio-group>
							</el-form-item>
						</el-col>
						<el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
							<el-form-item label="是否内嵌">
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
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">{{ state.dialog.submitTxt }}</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>

<script setup lang="ts" name="systemMenuDialog">
import { defineAsyncComponent, reactive, onMounted, ref, nextTick } from 'vue';
import { menuApi } from '/@/api/menu/index';
import { ElMessage } from 'element-plus';

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 引入组件
const IconSelector = defineAsyncComponent(() => import('/@/components/iconSelector/index.vue'));

// 定义变量内容
const menuDialogFormRef = ref();
const state = reactive({
	// 参数请参考 `/src/router/route.ts` 中的 `dynamicRoutes` 路由菜单格式
	ruleForm: {
		id:0,
		parentId: 0, // 上级菜单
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
	},
	menuList: [] as any[], // 上级菜单数据
	treeDefaultKeys: [] as any[],
	dialog: {
		isShowDialog: false,
		type: '',
		title: '',
		submitTxt: '',
	},
});

// 
const getMenuData = () => {
	let params = {}
	menuApi().searchPage(params).then((res: any)=>{
		state.menuList = [{
			id: 0,
			name:'顶级菜单',
			children: res.body
		}];
	}).catch(()=>{
		state.menuList = [{
			id: 0,
			name:'顶级菜单',
			children: [],
		}];
	});
};
// 打开弹窗
const openDialog = (type: string, row?: any) => {
	state.dialog.type = type;
	if (type === 'edit') {
		menuApi().detail(row.id).then((res:any)=>{
			if(res.code == 0){
				let menu = res.body;
				menu.icon = menu.icon ? menu.icon :'';
				menu.link = menu.link ? menu.link :'';
				state.ruleForm = menu;
				state.dialog.title = '修改菜单';
				state.dialog.submitTxt = '修 改';
				state.dialog.isShowDialog = true;
				addDisabled(state.menuList);

				let arr: number[] = [];
				findAllParent(menu.parentId, state.menuList, arr)
				state.treeDefaultKeys = arr;
			}
		})
		
	} else {
		state.dialog.title = '新增菜单';
		state.dialog.submitTxt = '新 增';
		// 清空表单，此项需加表单验证才能使用
		nextTick(() => {
			menuDialogFormRef.value.resetFields();
		});
		
		state.dialog.isShowDialog = true;
	}
};
// 关闭弹窗
const closeDialog = () => {
	state.dialog.isShowDialog = false;
};
// 是否内嵌下拉改变
const onSelectIframeChange = () => {
	if (state.ruleForm.isEmbedded) state.ruleForm.isExternalLinks = true;
	else state.ruleForm.isExternalLinks = false;
};
// 取消
const onCancel = () => {
	closeDialog();
};

// 查找树形的完整keys
const findAllParent = (parentId: number, menuList: any[], result: number[]) => {
	if(menuList.length === 0){
		return;
	}
	// 遍历存放树的数组
    for (let item of menuList) {
		let id = parseInt(item.id);
      // 遍历的数组元素存入path参数数组中
      result.push(id);
      // 如果目的节点的id值等于当前遍历元素的节点id值
      if (id === parentId) {
		result.push(parentId);
        return;
      }

      // 当前元素的children是数组
      const children = Array.isArray(item.children) ? item.children : [];
      // 递归遍历子数组内容
      findAllParent(parentId, children, result);
      // 利用回溯思想，当没有在当前叶树找到目的节点，依次删除存入到的path数组路径
      result.pop();
    }
}

// 提交
const onSubmit = () => {
	if (state.dialog.type === 'add') {
		menuApi().create(state.ruleForm).then(()=>{
			ElMessage.success('新增成功');
			emit('refresh');
			closeDialog(); // 关闭弹窗
		})
	}else{
		menuApi().update(state.ruleForm).then(()=>{
			ElMessage.success('更新成功');
			emit('refresh');
			closeDialog(); // 关闭弹窗
		})
	}
};

const addDisabled = (list: any[]) => {
  for(let e of list){
	if(e.id == state.ruleForm.id){
		e.disabled = true;
	}else{
		e.disabled = false;
	}
	if(e.children && e.children.length > 0){
		addDisabled(e.children);
	}
  }
}

// 页面加载时
onMounted(async () => {
	await getMenuData();
});

// 暴露变量
defineExpose({
	openDialog,
});
</script>
