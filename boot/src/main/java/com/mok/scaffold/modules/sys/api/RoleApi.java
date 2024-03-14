package com.mok.scaffold.modules.sys.api;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import com.mok.scaffold.common.R;
import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.modules.sys.cache.RoleCache;
import com.mok.scaffold.modules.sys.dto.RoleQueryDto;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping(value = Sys.API_PREFIX + "role")
public class RoleApi {

    private final RoleService roleService;

    @PostMapping
    @SaCheckPermission(value = "role:add", orRole = Sys.ADMIN_ROLE_ID)
    public R<Role> add(@RequestBody @Validated final Role role) {
        Role result = roleService.saveOrUpdate(role);
        RoleCache.clearAllEnableRoleList();
        return R.success(result);
    }

    @GetMapping
    @SaCheckPermission(value = "role:list", orRole = Sys.ADMIN_ROLE_ID)
    public R<Page<Role>> search(RoleQueryDto dto, Sort sort, final Pageable pageable) {
        final Page<Role> page = roleService.searchPage(Role.getTableName(), roleService.toMap(dto), sort, pageable);
        return R.success(page);
    }

    @GetMapping("/{id}")
    @SaCheckPermission(value = "role:detail", orRole = Sys.ADMIN_ROLE_ID)
    public R<Role> detail(@PathVariable final Long id) {
        final Optional<Role> role = roleService.get(id);
        return role.map(R::success).orElseGet(() -> R.error("未找到信息"));
    }

    @PutMapping
    @SaCheckPermission(value = "role:edit", orRole = Sys.ADMIN_ROLE_ID)
    public R<Role> update(@RequestBody @Validated final Role role) {
        Role result = roleService.saveOrUpdate(role);
        RoleCache.clearAllEnableRoleList();
        return R.success(result);
    }

    @DeleteMapping("/{id}")
    @SaCheckPermission(value = "role:delete", orRole = Sys.ADMIN_ROLE_ID)
    public R<Boolean> delete(@PathVariable final Long id) {
        if (roleService.deleteById(id)) {
            RoleCache.clearAllEnableRoleList();
            return R.success(true);
        }
        return R.error("删除失败");
    }

    @GetMapping("/options")
    @SaIgnore
    public R<List<RoleMiniVo>> listOptions() {
        return R.success(RoleCache.findAllEnableRoleList());
    }
}
