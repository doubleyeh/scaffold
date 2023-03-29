package com.mok.scaffold.modules.sys.api;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.Response;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "role")
public class RoleApi {

  private final RoleService roleService;

  @PostMapping
  public Response<Role> add(@RequestBody @Validated final Role role) {
    return Response.success(roleService.add(role));
  }

  @GetMapping
  public Response<Page<Role>> search(
      @QuerydslPredicate(root = Role.class) Predicate predicate, final Pageable pageable) {
    if (predicate == null) predicate = new BooleanBuilder();
    final Page<Role> page = roleService.searchPage(predicate, pageable);
    return Response.success(page);
  }

  @GetMapping("/{id}")
  public Response<Role> detail(@PathVariable final Long id) {
    final Optional<Role> role = roleService.get(id);
    return role.map(Response::success).orElseGet(() -> Response.error("未找到信息"));
  }

  @PutMapping
  public Response<Role> update(@RequestBody @Validated final Role role) {
    return Response.success(roleService.update(role));
  }

  @DeleteMapping("/{id}")
  public Response<Boolean> delete(@PathVariable final Long id) {
    if (roleService.deleteById(id)) {
      return Response.success(true);
    }
    return Response.error("删除失败");
  }
}
