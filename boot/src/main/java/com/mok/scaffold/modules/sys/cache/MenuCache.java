package com.mok.scaffold.modules.sys.cache;

import static com.mok.scaffold.common.constant.RedisKeys.ALL_ENABLE_MENU_LIST_KEY;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.logging.log4j.util.Strings;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.utils.SpringContextHolder;
import com.mok.scaffold.modules.sys.convert.MenuConvert;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.MenuService;
import com.mok.scaffold.modules.sys.vo.MenuVo;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
public final class MenuCache {
    private static final MenuService menuService;
    private static final MenuConvert menuConvert;
    private static final StringRedisTemplate redisTemplate;
    private static final ObjectMapper objectMapper;

    static {
        objectMapper = SpringContextHolder.getBean(ObjectMapper.class);
        menuService = SpringContextHolder.getBean(MenuService.class);
        menuConvert = SpringContextHolder.getBean(MenuConvert.class);
        redisTemplate = SpringContextHolder.getBean(StringRedisTemplate.class);
    }

    public static List<Menu> findAllEnableMenuList() {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(ALL_ENABLE_MENU_LIST_KEY))) {
            String json = redisTemplate.opsForValue().get(ALL_ENABLE_MENU_LIST_KEY);
            if (Strings.isNotBlank(json)) {
                try {
                    return objectMapper.readValue(json, new TypeReference<List<Menu>>() {});
                } catch (JsonProcessingException e) {
                    log.error("读取缓存菜单列表失败:", e);
                }
            }
        }

        List<Menu> menus = menuService.findNotHideList();
        try {
            redisTemplate.opsForValue().set(ALL_ENABLE_MENU_LIST_KEY, objectMapper.writeValueAsString(menus), 2,
                TimeUnit.DAYS);
        } catch (JsonProcessingException e) {
            log.error("缓存菜单列表失败:", e);
        }
        return menus;
    }

    public static List<MenuVo> findUserMenuList(Set<Role> myRoles) {
        List<Menu> list;
        if (CollectionUtils.isEmpty(myRoles)) {
            list = Collections.emptyList();
        } else {
            list = findAllEnableMenuList();
            if (myRoles.stream().noneMatch(x -> Sys.ADMIN_ROLE_ID.equalsIgnoreCase(x.getCode()))) {
                List<Long> menuIdList = new ArrayList<>(list.size());
                for (Role r : myRoles) {
                    if (CollectionUtils.isEmpty(r.getAuthorities())) {
                        continue;
                    }
                    menuIdList.addAll(r.getAuthorities().stream().map(Menu::getId).collect(Collectors.toList()));
                }
                List<Menu> tempList =
                    list.stream().filter(x -> menuIdList.contains(x.getId())).collect(Collectors.toList());
                Set<Menu> result = new HashSet<>(list.size());

                filterAllMenus(list, tempList, result);
                list = new ArrayList<>(result);
            }
        }
        return menuConvert.toVoList(list);
    }

    /**
     * 找出权限菜单中的所有父级菜单
     *
     * @param list 所有菜单
     * @param myMenus 权限菜单
     * @param result 结果菜单
     */
    private static void filterAllMenus(List<Menu> list, List<Menu> myMenus, final Set<Menu> result) {
        for (Menu m : myMenus) {
            result.add(m);
            if (Objects.isNull(m.getParentId()) || Objects.equals(0L, m.getParentId())) {
                continue;
            }

            Optional<Menu> p = list.stream().filter(x -> Objects.equals(m.getParentId(), x.getId())).findFirst();
            if (!p.isPresent()) {
                continue;
            }

            result.add(p.get());
            filterAllMenus(list, Collections.singletonList(p.get()), result);
        }
    }
}
