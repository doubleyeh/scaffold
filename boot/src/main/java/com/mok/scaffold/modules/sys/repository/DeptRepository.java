package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.modules.sys.entity.Dept;
import org.springframework.stereotype.Repository;

@Repository
public interface DeptRepository extends BaseRepository<Dept, Long>{

}
