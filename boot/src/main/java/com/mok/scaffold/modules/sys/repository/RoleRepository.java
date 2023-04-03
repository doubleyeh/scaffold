package com.mok.scaffold.modules.sys.repository;

import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.common.utils.JpaDslUtil;
import com.mok.scaffold.modules.sys.entity.QRole;
import com.mok.scaffold.modules.sys.entity.Role;

@Repository
public interface RoleRepository extends BaseRepository<Role, Long>, QuerydslBinderCustomizer<QRole> {

    @Override
    default void customize(QuerydslBindings bindings, QRole role) {
        bindings.bind(role.roleName)
            .first(((path, value) -> role.roleName.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    }
}
