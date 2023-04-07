package com.mok.scaffold.config;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.mok.scaffold.modules.sys.cache.MenuCache;
import com.mok.scaffold.modules.sys.cache.RoleCache;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.vo.MenuVo;

import cn.dev33.satoken.stp.StpInterface;

@Component
public class StpPermissionInterceptor implements StpInterface {
    @Override
    public List<String> getPermissionList(Object o, String s) {
        return MenuCache.findUserMenuList(RoleCache.getLoginUserRoles()).stream().map(MenuVo::getPermission)
            .collect(Collectors.toList());
    }

    @Override
    public List<String> getRoleList(Object o, String s) {
        return RoleCache.getLoginUserRoles().stream().map(Role::getCode).collect(Collectors.toList());
    }
}
