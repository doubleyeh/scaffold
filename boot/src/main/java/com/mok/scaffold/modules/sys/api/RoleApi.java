package com.mok.scaffold.modules.sys.api;

import java.util.List;
import java.util.Optional;

import com.mok.scaffold.modules.sys.cache.RoleCache;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.R;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping(value = Sys.API_PREFIX + "role")
public class RoleApi {

    private final RoleService roleService;

    private final RoleCache roleCache;

    @PostMapping
    public R<Role> add(@RequestBody @Validated final Role role) {
        Role result = roleService.saveOrUpdate(role);
        roleCache.clearAllEnableRoleList();
        return R.success(result);
    }

    @GetMapping
    public R<Page<Role>> search(@QuerydslPredicate(root = Role.class) Predicate predicate, final Pageable pageable) {
        if (predicate == null)
            predicate = new BooleanBuilder();
        final Page<Role> page = roleService.searchPage(predicate, pageable);
        return R.success(page);
    }

    @GetMapping("/{id}")
    public R<Role> detail(@PathVariable final Long id) {
        final Optional<Role> role = roleService.get(id);
        return role.map(R::success).orElseGet(() -> R.error("未找到信息"));
    }

    @PutMapping
    public R<Role> update(@RequestBody @Validated final Role role) {
        Role result = roleService.saveOrUpdate(role);
        roleCache.clearAllEnableRoleList();
        return R.success(result);
    }

    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable final Long id) {
        if (roleService.deleteById(id)) {
            roleCache.clearAllEnableRoleList();
            return R.success(true);
        }
        return R.error("删除失败");
    }

    @GetMapping("/options")
    public R<List<RoleMiniVo>> listOptions() {
        return R.success(roleCache.findAllEnableRoleList());
    }
}
