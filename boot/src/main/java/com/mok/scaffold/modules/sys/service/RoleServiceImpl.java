package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import com.mok.scaffold.modules.sys.repository.RoleRepository;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class RoleServiceImpl extends CurdServiceImpl<Role, Long, RoleRepository> implements RoleService {

    private final JdbcClient jdbcClient;

    private final MenuRepository menuRepository;
    private final RoleRepository roleRepository;

    public RoleServiceImpl(JdbcClient jdbcClient, MenuRepository menuRepository, RoleRepository roleRepository) {
        this.jdbcClient = jdbcClient;
        this.menuRepository = menuRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<RoleMiniVo> listRoleOptions() {
        String sql = "select id, role_name, code from sys_role where state = ? ";
        return jdbcClient.sql(sql)
                .param(true)
                .query(RoleMiniVo.class)
                .list();
    }

    @Override
    public Role saveOrUpdate(Role role) {
        Optional<Role> roleOpt = roleRepository.findRoleByCode(role.getCode());
        Long roleId = roleOpt.map(Role::getId).orElse(null);
        if (!Objects.equals(roleId, role.getId())) {
            throw new RuntimeException("角色编码[" + role.getCode() + "]已存在");
        }

        if (!CollectionUtils.isEmpty(role.getAuthorities())) {
            Iterable<Menu> menus = menuRepository
                .findAllById(role.getAuthorities().stream().map(Menu::getId).distinct().collect(Collectors.toList()));
            role.setAuthorities(StreamSupport.stream(menus.spliterator(), false).collect(Collectors.toList()));
        }
        return Objects.isNull(role.getId()) ? add(role) : update(role);
    }
}
