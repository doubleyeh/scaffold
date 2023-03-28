package com.mok.scaffold.modules.sys.api;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.service.MenuService;
import com.mok.scaffold.modules.sys.service.MenuService;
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
@RequestMapping(value = Constant.API_PREFIX + "menu")
public class MenuApi {

  private final MenuService menuService;

  @PostMapping
  public ResponseEntity<Menu> add(@RequestBody @Validated Menu menu) {
    return ResponseEntity.ok(menuService.add(menu));
  }

  @GetMapping
  public ResponseEntity<Page<Menu>> search(
      @QuerydslPredicate(root = Menu.class) Predicate predicate, final Pageable pageable) {
    if (predicate == null) predicate = new BooleanBuilder();
    Page<Menu> page = menuService.searchPage(predicate, pageable);
    return ResponseEntity.ok(page);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Menu> detail(@PathVariable Long id) {
    Optional<Menu> Menu = menuService.get(id);
    return Menu.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.badRequest().build());
  }

  @PutMapping
  public ResponseEntity<Menu> update(@RequestBody @Validated Menu menu) {
    return ResponseEntity.ok(menuService.update(menu));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Boolean> delete(@PathVariable Long id) {
    if (menuService.deleteById(id)) {
      return ResponseEntity.ok(true);
    }
    return ResponseEntity.badRequest().build();
  }
}
