package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.repository.RoleRepository;
import com.mok.scaffold.modules.sys.vo.MenuVo;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class RoleServiceImpl extends CurdServiceImpl<Role, Long, RoleRepository> implements RoleService {

    private final MenuService menuService;
    private final RoleRepository roleRepository;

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
            Iterable<Menu> menus = menuService
                .findAllById(role.getAuthorities().stream().map(Menu::getId).distinct().collect(Collectors.toList()));
            role.setAuthorities(StreamSupport.stream(menus.spliterator(), false).collect(Collectors.toList()));
        }
        return Objects.isNull(role.getId()) ? add(role) : update(role);
    }

    @Override
    public Set<Role> findRoleByUserId(Long userId) {
        String sql = """
                select t1.* from sys_role as t1\s
                inner join sys_user_role as t2 on t2.role_id=t1.id\s
                where t1.deleted=0 and t2.user_id = :userId
                """;
        Set<Role> roles = jdbcClient.sql(sql)
                .param("userId", userId)
                .query(Role.class).set();
        if(!roles.isEmpty()){
            List<MenuVo> menus = menuService.findByRoleIds(roles.stream().map(Role::getId).collect(Collectors.toList()));
            roles.forEach(r-> r.setAuthorities(menus.stream().filter(x->Objects.equals(x.getRoleId(), r.getId())).collect(Collectors.toList())));
        }
        return roles;
    }
}
