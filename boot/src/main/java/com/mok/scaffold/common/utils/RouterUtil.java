package com.mok.scaffold.common.utils;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.util.CollectionUtils;

import com.google.common.base.Strings;
import com.mok.scaffold.modules.sys.vo.MenuVo;
import com.mok.scaffold.modules.sys.vo.Router;

/**
 * 菜单转路由工具类
 */
public class RouterUtil {

    public static List<MenuVo> transToTree(List<MenuVo> sources) {
        if (CollectionUtils.isEmpty(sources)) {
            return Collections.emptyList();
        }
        Map<Long, MenuVo> sourceMap = sources.stream().collect(Collectors.toMap(MenuVo::getId, e -> e));
        Map<Long, List<MenuVo>> pIdToChildrenListMap =
            sources.stream().collect(Collectors.groupingBy(MenuVo::getParentId));
        List<Long> willBeRemovedIdList = new LinkedList<>();
        for (Map.Entry<Long, List<MenuVo>> entry : pIdToChildrenListMap.entrySet()) {
            MenuVo leaf = sourceMap.get(entry.getKey());
            if (Objects.isNull(leaf)) {
                continue;
            }
            leaf.setChildren(
                entry.getValue().stream().sorted(Comparator.comparing(MenuVo::getSort)).collect(Collectors.toList()));
            willBeRemovedIdList.add(entry.getKey());
        }
        willBeRemovedIdList.forEach(pIdToChildrenListMap::remove);
        // 获取顶级
        return pIdToChildrenListMap.values().stream().flatMap(Collection::stream)
            .sorted(Comparator.comparing(MenuVo::getSort)).collect(Collectors.toList());
    }

    public static List<Router> buildRouter(List<MenuVo> list) {
        List<MenuVo> menuList = list.stream().filter(x->Objects.equals(x.getType(), 1)).collect(Collectors.toList());
        List<MenuVo> treeList = transToTree(menuList);

        return menuToRouter(treeList);
    }

    public static List<Router> menuToRouter(List<MenuVo> list) {
        List<Router> routers = new ArrayList<>(list.size());
        Router r;
        Router.RouterMeta meta;
        for (MenuVo vo : list) {
            r = new Router();
            r.setPath(vo.getRouterPath());
            r.setName(vo.getRouterName());
            r.setComponent(Strings.nullToEmpty(vo.getComponent()));

            meta = new Router.RouterMeta();

            List<MenuVo> children = vo.getChildren();
            if (Objects.isNull(children) || children.isEmpty()) {
                r.setRedirect(Strings.nullToEmpty(vo.getRedirect()));
                r.setChildren(Collections.emptyList());
            } else {
                r.setRedirect("");
                r.setChildren(menuToRouter(children));
            }
            r.setMeta(meta);

            if (!Strings.isNullOrEmpty(vo.getIcon())) {
                meta.setIcon(vo.getIcon());
            }
            meta.setTitle(vo.getName());
            meta.setIsHide(vo.getHide());
            meta.setIsFrame(vo.getIsEmbedded());
            meta.setIsKeepAlive(vo.getCache());
            meta.setIsLink(vo.getIsExternalLinks());
            meta.setIsAffix(false);

            routers.add(r);
        }
        return routers;
    }
}
