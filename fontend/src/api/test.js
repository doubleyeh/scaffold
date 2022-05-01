/*
 * @Descripttion:
 * @version:
 * @Date: 2021-04-20 16:35:04
 * @LastEditTime: 2021-04-21 09:37:00
 * @Author: huzhushan@126.com
 
 */
import request from '@/utils/request';

// 测试
export const TestError = () => {
  return request({
    url: '/api/500',
    method: 'get',
  });
};
