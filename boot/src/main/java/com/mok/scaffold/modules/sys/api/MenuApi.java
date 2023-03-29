//package com.mok.scaffold.modules.sys.api;
//
//import com.mok.scaffold.common.Constant;
//import com.mok.scaffold.common.R;
//import com.mok.scaffold.modules.sys.entity.Menu;
//import com.mok.scaffold.modules.sys.service.MenuService;
//import com.querydsl.core.BooleanBuilder;
//import com.querydsl.core.types.Predicate;
//import java.util.Optional;
//import lombok.AllArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.querydsl.binding.QuerydslPredicate;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//@AllArgsConstructor
//@RestController
//@RequestMapping(value = Constant.API_PREFIX + "menu")
//public class MenuApi {
//
//  private final MenuService menuService;
//
//  @PostMapping
//  public R<Menu> add(@RequestBody @Validated final Menu menu) {
//    return R.success(menuService.add(menu));
//  }
//
//  @GetMapping
//  public R<Page<Menu>> search(
//      @QuerydslPredicate(root = Menu.class) Predicate predicate, final Pageable pageable) {
//    if (predicate == null) predicate = new BooleanBuilder();
//    final Page<Menu> page = menuService.searchPage(predicate, pageable);
//    return R.success(page);
//  }
//
//  @GetMapping("/{id}")
//  public R<Menu> detail(@PathVariable final Long id) {
//    final Optional<Menu> Menu = menuService.get(id);
//    return Menu.map(R::success).orElseGet(() -> R.error("未找到信息"));
//  }
//
//  @PutMapping
//  public R<Menu> update(@RequestBody @Validated final Menu menu) {
//    return R.success(menuService.update(menu));
//  }
//
//  @DeleteMapping("/{id}")
//  public R<Boolean> delete(@PathVariable final Long id) {
//    if (menuService.deleteById(id)) {
//      return R.success(true);
//    }
//    return R.error("删除失败");
//  }
//}
