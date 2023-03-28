package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.JpaDslUtil;
import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.QMenu;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuRepository
    extends BaseRepository<Menu, Long>, QuerydslBinderCustomizer<QMenu> {

  @Override
  default void customize(QuerydslBindings bindings, QMenu menu) {
    bindings
        .bind(menu.name)
        .first(((path, value) -> menu.name.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings
        .bind(menu.code)
        .first(((path, value) -> menu.code.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings.bind(menu.parentId).first(((path, value) -> menu.parentId.eq(value)));
    bindings.bind(menu.disabled).first(((path, value) -> menu.disabled.eq(value)));
  }
}
