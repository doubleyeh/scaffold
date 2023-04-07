package com.mok.scaffold.modules.sys.cache;

import static cn.dev33.satoken.exception.NotLoginException.TOKEN_TIMEOUT;
import static cn.dev33.satoken.exception.NotLoginException.TOKEN_TIMEOUT_MESSAGE;
import static com.mok.scaffold.common.constant.RedisKeys.ALL_ENABLE_ROLE_LIST_KEY;
import static com.mok.scaffold.common.constant.RedisKeys.LOGIN_USER_ROLES_KEY;

import java.util.*;
import java.util.concurrent.TimeUnit;

import cn.dev33.satoken.exception.NotLoginException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.StringRedisTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.common.utils.SpringContextHolder;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;

import cn.dev33.satoken.stp.StpUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
public class RoleCache {

    private static final RoleService roleService;
    private static final StringRedisTemplate redisTemplate;
    private static final ObjectMapper objectMapper;
    private static final UserService userService;

    static {
        objectMapper = SpringContextHolder.getBean(ObjectMapper.class);
        roleService = SpringContextHolder.getBean(RoleService.class);
        redisTemplate = SpringContextHolder.getBean(StringRedisTemplate.class);
        userService = SpringContextHolder.getBean(UserService.class);
    }

    /**
     * 查找所有启用状态的角色(从缓存查，没有再从数据库查并存入缓存)
     * 
     * @return 角色列表
     */
    public static List<RoleMiniVo> findAllEnableRoleList() {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(ALL_ENABLE_ROLE_LIST_KEY))) {
            String json = redisTemplate.opsForValue().get(ALL_ENABLE_ROLE_LIST_KEY);
            if (Strings.isNotBlank(json)) {
                try {
                    return objectMapper.readValue(json, new TypeReference<List<RoleMiniVo>>() {});
                } catch (JsonProcessingException e) {
                    log.error("读取缓存角色列表失败:", e);
                }
            }
        }

        List<RoleMiniVo> roleList = roleService.listRoleOptions();
        try {
            redisTemplate.opsForValue().set(ALL_ENABLE_ROLE_LIST_KEY, objectMapper.writeValueAsString(roleList), 2,
                TimeUnit.DAYS);
        } catch (JsonProcessingException e) {
            log.error("缓存角色列表失败:", e);
        }
        return roleList;
    }

    /**
     * 删除角色列表缓存
     */
    public static void clearAllEnableRoleList() {
        redisTemplate.delete(ALL_ENABLE_ROLE_LIST_KEY);
        // 删除所有登录用户的角色
        String loginUserKey = "sys:login:user:*";
        Set<String> keys = new HashSet<>(1000);
        Cursor<String> cursor = null;
        try {
            cursor = redisTemplate.scan(ScanOptions.scanOptions().match(loginUserKey).count(1000).build());
            while (cursor.hasNext()) {
                keys.add(cursor.next());
            }
            redisTemplate.delete(keys);
        } finally {
            if (Objects.nonNull(cursor)) {
                cursor.close();
            }
        }
    }

    public static Set<Role> getLoginUserRoles() {
        String key = String.format(LOGIN_USER_ROLES_KEY, StpUtil.getLoginId(""));
        if (Boolean.TRUE.equals(redisTemplate.hasKey(key))) {
            String json = redisTemplate.opsForValue().get(key);
            if (Strings.isBlank(json)) {
                return Collections.emptySet();
            }
            try {
                return objectMapper.readValue(json, new TypeReference<Set<Role>>() {});
            } catch (JsonProcessingException e) {
                log.error("读取用户缓存角色列表失败:", e);
            }
        }

        Optional<User> user = userService.findByUserName(StpUtil.getLoginId(""));
        if (!user.isPresent()) {
            throw new NotLoginException(TOKEN_TIMEOUT_MESSAGE, RoleCache.class.getSimpleName() , TOKEN_TIMEOUT);
        }
        User u = user.get();
        RoleCache.cacheLoginUserRoles(u);
        return u.getRoles();
    }

    public static void cacheLoginUserRoles(User user) {
        if (Objects.isNull(user)) {
            return;
        }

        String key = String.format(LOGIN_USER_ROLES_KEY, user.getUserName());
        try {
            redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(user.getRoles()), 1, TimeUnit.DAYS);
        } catch (JsonProcessingException e) {
            log.error("缓存用户角色列表失败:", e);
        }
    }

    public static void clearLoginUserRoles(String userName) {
        String key = String.format(LOGIN_USER_ROLES_KEY, userName);
        redisTemplate.delete(key);
    }
}
