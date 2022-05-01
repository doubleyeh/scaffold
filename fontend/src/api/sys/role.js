import request from '@/utils/request';

// 角色列表
export const GetRoleList = (params) => {
  return request({
    url: '/api/sys/role',
    method: 'get',
    params,
  });
};
