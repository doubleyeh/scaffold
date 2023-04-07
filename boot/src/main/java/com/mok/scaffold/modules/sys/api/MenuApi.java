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
import com.mok.scaffold.modules.sys.service.MenuService;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.MenuVo;
import com.mok.scaffold.modules.sys.vo.Router;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping(value = Sys.API_PREFIX + "menu")
public class MenuApi {

    private final MenuService menuService;

    private final UserService userService;

    private final MenuConvert menuConvert;

    @PostMapping
    @SaCheckPermission(value = "menu:add", orRole = Sys.ADMIN_ROLE_ID)
    public R<Menu> add(@RequestBody @Validated final Menu menu) {
        return R.success(menuService.add(menu));
    }

    @GetMapping
    @SaCheckPermission(value = "menu:list", orRole = Sys.ADMIN_ROLE_ID)
    public R<List<MenuVo>> search(@QuerydslPredicate(root = Menu.class) Predicate predicate, final Pageable pageable) {
        if (predicate == null)
            predicate = new BooleanBuilder();
        final Page<Menu> page = menuService.searchPage(predicate, pageable);
        List<Menu> list = page.getContent();
        List<MenuVo> voList = menuConvert.toVoList(list);
        return R.success(CollectionUtils.isEmpty(voList) ? Collections.emptyList() : RouterUtil.transToTree(voList));
    }

    @GetMapping("/{id}")
    @SaCheckPermission(value = "menu:detail", orRole = Sys.ADMIN_ROLE_ID)
    public R<Menu> detail(@PathVariable final Long id) {
        final Optional<Menu> Menu = menuService.get(id);
        return Menu.map(R::success).orElseGet(() -> R.error("未找到信息"));
    }

    @PutMapping
    @SaCheckPermission(value = "menu:edit", orRole = Sys.ADMIN_ROLE_ID)
    public R<Menu> update(@RequestBody @Validated final Menu menu) {
        return R.success(menuService.update(menu));
    }

    @DeleteMapping("/{id}")
    @SaCheckPermission(value = "menu:delete", orRole = Sys.ADMIN_ROLE_ID)
    public R<Boolean> delete(@PathVariable final Long id) {
        if (menuService.deleteById(id)) {
            return R.success(true);
        }
        return R.error("删除失败");
    }

    @GetMapping("/router")
    @SaIgnore
    public R<List<Router>> userRouters() {
        Set<Role> roles = RoleCache.getLoginUserRoles();
        List<MenuVo> list = MenuCache.findUserMenuList(roles);
        return R.success(RouterUtil.buildRouter(list));
    }
}
