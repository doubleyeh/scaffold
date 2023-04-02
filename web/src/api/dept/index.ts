import request from '/@/utils/request';

export function deptApi(){
	return {
		searchPage: (params?: object)=>{
			return request({
				url: '/api/sys/dept',
				method: 'get',
				params,
			})
		},
		detail: (id: number)=>{
			return request({
				url:'/api/sys/dept/'+id,
				method: 'get',
			})
		},
		create: (data: object)=>{
			return request({
				url:'/api/sys/dept',
				method:'post',
				data,
			})
		},
		update: (data: object)=>{
			return request({
				url:'/api/sys/dept',
				method:'put',
				data,
			})
		},
		delete: (id: number) => {
			return request({
				url:'/api/sys/dept/'+id,
				method:'delete',
			})
		}
	}
}
