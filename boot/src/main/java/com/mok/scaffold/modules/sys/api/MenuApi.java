package com.mok.scaffold.modules.sys.api;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mok.scaffold.common.R;
import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.utils.RouterUtil;
import com.mok.scaffold.modules.sys.cache.MenuCache;
import com.mok.scaffold.modules.sys.cache.RoleCache;
import com.mok.scaffold.modules.sys.convert.MenuConvert;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.MenuService;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.MenuVo;
import com.mok.scaffold.modules.sys.vo.Router;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import cn.dev33.satoken.stp.StpUtil;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping(value = Sys.API_PREFIX + "menu")
public class MenuApi {

    private final MenuService menuService;

    private final UserService userService;

    private final MenuConvert menuConvert;

    @PostMapping
    public R<Menu> add(@RequestBody @Validated final Menu menu) {
        return R.success(menuService.add(menu));
    }

    @GetMapping
    public R<List<MenuVo>> search(@QuerydslPredicate(root = Menu.class) Predicate predicate, final Pageable pageable) {
        if (predicate == null)
            predicate = new BooleanBuilder();
        final Page<Menu> page = menuService.searchPage(predicate, pageable);
        List<Menu> list = page.getContent();
        List<MenuVo> voList = menuConvert.toVoList(list);
        return R.success(CollectionUtils.isEmpty(voList) ? Collections.emptyList() : RouterUtil.transToTree(voList));
    }

    @GetMapping("/{id}")
    public R<Menu> detail(@PathVariable final Long id) {
        final Optional<Menu> Menu = menuService.get(id);
        return Menu.map(R::success).orElseGet(() -> R.error("未找到信息"));
    }

    @PutMapping
    public R<Menu> update(@RequestBody @Validated final Menu menu) {
        return R.success(menuService.update(menu));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable final Long id) {
        if (menuService.deleteById(id)) {
            return R.success(true);
        }
        return R.error("删除失败");
    }

    @GetMapping("/router")
    public R<List<Router>> userRouters() {
        Set<Role> roles = RoleCache.getLoginUserRoles();

        if (CollectionUtils.isEmpty(roles)) {
            Optional<User> user = userService.findByUserName(StpUtil.getLoginId(""));
            if (!user.isPresent()) {
                return R.error("用户不存在");
            }
            roles = user.get().getRoles();
            RoleCache.cacheLoginUserRoles(user.get());
        }

        List<MenuVo> list = MenuCache.findUserMenuList(roles);
        return R.success(RouterUtil.buildRouter(list));
    }
}
