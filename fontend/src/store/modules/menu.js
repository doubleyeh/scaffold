import { fixedRoutes, asyncRoutes } from '@/router';
import { GetMenus } from '@/api/menu';
import router from '@/router';

// const hasPermission = (role, route) => {
//   if (!!route.meta && !!route.meta.roles && !route.meta.roles.includes(role)) {
//     return false
//   }
//   return true
// }

const generateUrl = (path, parentPath) => {
  return path.startsWith('/') ? path : path ? `${parentPath}/${path}` : parentPath;
};

const getFilterRoutes = (targetRoutes, ajaxRoutes) => {
  const filterRoutes = [];

  ajaxRoutes.forEach((item) => {
    const target = targetRoutes.find((target) => target.name === item.name);

    if (target) {
      const { children: targetChildren, ...rest } = target;
      const route = {
        ...rest,
      };

      if (item.children) {
        route.children = getFilterRoutes(targetChildren, item.children);
      }

      filterRoutes.push(route);
    }
  });

  return filterRoutes;
};

const getFilterMenus = (arr, parentPath = '') => {
  const menus = [];

  arr.forEach((item) => {
    if (!item.hidden) {
      const menu = {
        url: generateUrl(item.path, parentPath),
        title: item.meta.title,
        icon: item.icon,
      };
      if (item.children) {
        if (item.children.filter((child) => !child.hidden).length <= 1) {
          menu.url = generateUrl(item.children[0].path, menu.url);
        } else {
          menu.children = getFilterMenus(item.children, menu.url);
        }
      }
      menus.push(menu);
    }
  });

  return menus;
};

/**
 * 后台数据转前台菜单
 * @param {后台数据} list
 */
const turnToMenus = (list = []) => {
  const menus = [];

  list.forEach((item) => {
    let name = item.path.substring(item.path.lastIndexOf('/') + 1);
    let menu = {
      path: item.path,
      name: name,
      meta: {
        title: item.name,
      },
      component: item.type == 0 ? '@/layout/index.vue' : '@/view/' + item.path + '.vue',
      icon: item.icon ? item.icon : 'el-icon-location',
      children: [
        {
          path: '',
          name: name + 'List',
          component: '@/view/' + item.path + '/index.vue',
          meta: {
            title: item.name,
          },
        },
      ],
    };

    router.addRoute({
      path: menu.path,
      icon: menu.icon,
      meta: menu.meta,
      component: () => import(`${menu.component}`)
    })

    if (item.children && item.children.length > 0) {
      const subMenus = turnToMenus(item.children);
      menu.children = menu.children.concat(subMenus);
    }

    menus.push(menu);
  });

  return menus;
};

export default {
  namespaced: true,
  state: {
    menus: [],
  },
  mutations: {
    SET_MENUS(state, data) {
      state.menus = data;
    },
  },
  actions: {
    async generateMenus({ commit }, userinfo) {
      // // 方式一：只有固定菜单
      // const menus = getFilterMenus(fixedRoutes)
      // commit('SET_MENUS', menus)

      // 方式二：有动态菜单
      // 从后台获取菜单
      const { code, data } = await GetMenus({});

      if (+code === 200) {
        const authorityMenus = turnToMenus(data);

        // 过滤出需要添加的动态路由
        // const filterRoutes = getFilterRoutes(asyncRoutes, data)
        authorityMenus.forEach(route => router.addRoute(route))

        // 生成菜单
        const menus = getFilterMenus([...fixedRoutes, ...authorityMenus])
        // const menus = fixedRoutes.concat(authorityMenzus);
        commit('SET_MENUS', menus);
      }
    },
  },
};
