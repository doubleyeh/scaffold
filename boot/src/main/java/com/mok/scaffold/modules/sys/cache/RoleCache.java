package com.mok.scaffold.modules.sys.cache;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.mok.scaffold.common.constant.RedisKeys.ALL_ENABLE_ROLE_LIST_KEY;

@AllArgsConstructor
@Component
@Slf4j
public class RoleCache {

    private final RoleService roleService;
    private final StringRedisTemplate redisTemplate;

    private final ObjectMapper objectMapper;

    /**
     * 查找所有启用状态的角色(从缓存查，没有再从数据库查并存入缓存)
     * @return 角色列表
     */
    public List<RoleMiniVo> findAllEnableRoleList(){
        if(Boolean.TRUE.equals(redisTemplate.hasKey(ALL_ENABLE_ROLE_LIST_KEY))){
            String json = redisTemplate.opsForValue().get(ALL_ENABLE_ROLE_LIST_KEY);
            if(Strings.isNotBlank(json)){
                try {
                    return objectMapper.readValue(json, new TypeReference<List<RoleMiniVo>>() {
                    });
                } catch (JsonProcessingException e) {
                    log.error("读取缓存角色列表失败:", e);
                }
            }
        }

        List<RoleMiniVo> roleList = roleService.listRoleOptions();
        try {
            redisTemplate.opsForValue().set(ALL_ENABLE_ROLE_LIST_KEY, objectMapper.writeValueAsString(roleList), 2, TimeUnit.DAYS);
        } catch (JsonProcessingException e) {
            log.error("缓存角色列表失败:", e);
        }
        return roleList;
    }

    /**
     * 删除角色列表缓存
     */
    public void clearAllEnableRoleList(){
        redisTemplate.delete(ALL_ENABLE_ROLE_LIST_KEY);
    }
}
