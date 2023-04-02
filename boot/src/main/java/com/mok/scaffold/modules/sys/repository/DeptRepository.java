package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.common.utils.JpaDslUtil;
import com.mok.scaffold.modules.sys.entity.Dept;
import com.mok.scaffold.modules.sys.entity.QDept;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

@Repository
public interface DeptRepository
    extends BaseRepository<Dept, Long>, QuerydslBinderCustomizer<QDept> {

  @Override
  default void customize(QuerydslBindings bindings, QDept dept) {
    bindings
        .bind(dept.name)
        .first(((path, value) -> dept.name.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    bindings.bind(dept.parentId).first(((path, value) -> dept.parentId.eq(value)));
  }
}
