import request from '/@/utils/request';

export function roleApi() {
  return {
    searchPage: (params?: object) => {
      return request({
        url: '/api/sys/role',
        method: 'get',
        params,
      });
    },
    detail: (id: string) => {
      return request({
        url: '/api/sys/role/' + id,
        method: 'get',
      });
    },
    create: (data: object) => {
      return request({
        url: '/api/sys/role',
        method: 'post',
        data,
      });
    },
    update: (data: object) => {
      return request({
        url: '/api/sys/role',
        method: 'put',
        data,
      });
    },
    delete: (id: string) => {
      return request({
        url: '/api/sys/role/' + id,
        method: 'delete',
      });
    },
    listRoleOptions: () => {
      return request({
        url: '/api/sys/role/options',
        method: 'get',
      });
    },
  };
}
