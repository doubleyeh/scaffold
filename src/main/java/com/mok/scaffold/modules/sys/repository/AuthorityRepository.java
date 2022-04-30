package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.JpaDslUtil;
import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.modules.sys.entity.Authority;
import com.mok.scaffold.modules.sys.entity.QAuthority;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorityRepository
    extends BaseRepository<Authority, Long>, QuerydslBinderCustomizer<QAuthority> {

  @Override
  default void customize(QuerydslBindings bindings, QAuthority authority) {
    bindings
        .bind(authority.name)
        .first(((path, value) -> authority.name.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings
        .bind(authority.code)
        .first(((path, value) -> authority.code.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings.bind(authority.parentId).first(((path, value) -> authority.parentId.eq(value)));
    bindings.bind(authority.disabled).first(((path, value) -> authority.disabled.eq(value)));
  }
}
