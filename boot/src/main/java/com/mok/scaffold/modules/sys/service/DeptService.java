package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Dept;
import com.mok.scaffold.modules.sys.vo.DeptVo;

import java.util.List;

public interface DeptService extends CurdService<Dept, Long> {

  List<DeptVo> findDeptTreeList();
}
