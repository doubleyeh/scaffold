package com.mok.scaffold.modules.sys.service;

import org.springframework.stereotype.Service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.repository.RoleRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RoleServiceImpl extends CurdServiceImpl<Role, Long, RoleRepository> implements RoleService {}
