package com.mok.scaffold.common.constant;

public interface RedisKeys {
    /**
     * 角色列表
     */
    String ALL_ENABLE_ROLE_LIST_KEY = "sys:role";

    /**
     * 当前登录用户的角色
     */
    String LOGIN_USER_ROLES_KEY = "sys:login:user:%s:roles";

    /**
     * 菜单列表
     */
    String ALL_ENABLE_MENU_LIST_KEY = "sys:menu";
}
