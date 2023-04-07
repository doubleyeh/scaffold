package com.mok.scaffold.modules.sys.service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.QRole;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import com.mok.scaffold.modules.sys.repository.RoleRepository;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RoleServiceImpl extends CurdServiceImpl<Role, Long, RoleRepository> implements RoleService {

    private final JPAQueryFactory jpaQueryFactory;

    private final MenuRepository menuRepository;

    @Override
    public List<RoleMiniVo> listRoleOptions() {
        QRole qRole = QRole.role;
        return jpaQueryFactory.select(qRole.id, qRole.roleName).from(qRole).where(qRole.state.eq(true)).fetch().stream()
            .map(tuple -> RoleMiniVo.builder().roleName(tuple.get(qRole.roleName)).id(tuple.get(qRole.id)).build())
            .collect(Collectors.toList());
    }

    @Override
    public Role saveOrUpdate(Role role) {
        QRole qRole = QRole.role;
        Long roleId = jpaQueryFactory.select(qRole.id).from(qRole).where(qRole.code.eq(role.getCode())).fetchOne();
        if (!Objects.equals(roleId, role.getId())) {
            throw new RuntimeException("角色编码[" + role.getCode() + "]已存在");
        }

        if (!CollectionUtils.isEmpty(role.getAuthorities())) {
            List<Menu> menus = menuRepository
                .findAllById(role.getAuthorities().stream().map(Menu::getId).distinct().collect(Collectors.toList()));
            role.setAuthorities(menus);
        }
        return Objects.isNull(role.getId()) ? add(role) : update(role);
    }
}
