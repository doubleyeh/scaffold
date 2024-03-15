package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;

import java.util.List;
import java.util.Set;

public interface RoleService extends CurdService<Role, Long> {

    List<RoleMiniVo> listRoleOptions();

    Role saveOrUpdate(Role role);

    Set<Role> findRoleByUserId(Long userId);
}
