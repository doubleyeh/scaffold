/*
 * @Descripttion:
 * @version:
 * @Date: 2021-04-20 11:06:21
 * @LastEditTime: 2021-07-26 14:37:08
 * @Author: huzhushan@126.com
 
 */
// home.js
const Layout = () => import('@/layout/index.vue');
const Home = () => import('@/views/home/index.vue');

export default [
  {
    path: '/home',
    component: Layout,
    name: 'Dashboard',
    meta: {
      title: '工作台',
    },
    icon: 'home',
    children: [
      {
        path: '',
        name: 'home',
        component: Home,
        meta: {
          title: '首页',
          affix: true,
        },
      },
    ],
  },
];
