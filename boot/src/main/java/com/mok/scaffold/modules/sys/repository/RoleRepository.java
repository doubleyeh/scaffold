package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.modules.sys.entity.Role;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends BaseRepository<Role, Long>{

    Optional<Role> findRoleByCode(String code);
}
