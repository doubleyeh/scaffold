import request from '/@/utils/request';

export function userApi(){
	return {
		searchPage: (params?: object)=>{
			return request({
				url: '/api/sys/user',
				method: 'get',
				params,
			})
		},
		detail: (id: number)=>{
			return request({
				url:'/api/sys/user/'+id,
				method: 'get',
			})
		},
		create: (data: object)=>{
			return request({
				url:'/api/sys/user',
				method:'post',
				data,
			})
		},
		update: (data: object)=>{
			return request({
				url:'/api/sys/user',
				method:'put',
				data,
			})
		},
		delete: (id: number) => {
			return request({
				url:'/api/sys/user/'+id,
				method:'delete',
			})
		}
	}
}
