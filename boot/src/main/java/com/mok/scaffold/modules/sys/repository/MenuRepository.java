package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.common.utils.JpaDslUtil;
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
        .bind(menu.routerName)
        .first(((path, value) -> menu.routerName.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings.bind(menu.parentId).first(((path, value) -> menu.parentId.eq(value)));
    bindings.bind(menu.hide).first(((path, value) -> menu.hide.eq(value)));
  }
}
