/*
 * @Descripttion:
 * @version:
 * @Date: 2021-04-20 11:06:21
 * @LastEditTime: 2021-04-21 09:36:55
 * @Author: huzhushan@126.com
 */
import request from '@/utils/request';

// 登录接口
export const Login = (data) => {
  return request({
    url: '/api/login',
    method: 'post',
    data,
  });
};

// 退出
export const Logout = () => {
  return request({
    url: '/api/logout',
    method: 'post',
  });
};

// 获取登录用户信息
export const GetUserinfo = () => {
  return request({
    url: '/api/userinfo',
    method: 'get',
  });
};
