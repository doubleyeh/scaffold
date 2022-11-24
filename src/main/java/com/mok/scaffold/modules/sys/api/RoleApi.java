package com.mok.scaffold.modules.sys.api;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "role")
public class RoleApi {

  private final RoleService roleService;

  @PostMapping
  public ResponseEntity<Role> add(@RequestBody @Validated Role role) {
    return ResponseEntity.ok(roleService.add(role));
  }

  @GetMapping
  public ResponseEntity<Page<Role>> search(
      @QuerydslPredicate(root = Role.class) Predicate predicate, final Pageable pageable) {
    if (predicate == null) predicate = new BooleanBuilder();
    Page<Role> page = roleService.searchPage(predicate, pageable);
    return ResponseEntity.ok(page);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Role> detail(@PathVariable Long id) {
    Optional<Role> role = roleService.get(id);
    return role.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.badRequest().build());
  }

  @PutMapping
  public ResponseEntity<Role> update(@RequestBody @Validated Role role) {
    return ResponseEntity.ok(roleService.update(role));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Boolean> delete(@PathVariable Long id) {
    if (roleService.deleteById(id)) {
      return ResponseEntity.ok(true);
    }
    return ResponseEntity.badRequest().build();
  }
}
