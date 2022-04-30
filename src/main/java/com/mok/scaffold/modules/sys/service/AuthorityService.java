package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Authority;

import java.util.List;

public interface AuthorityService extends CurdService<Authority, Long> {

  List<Authority> findNotDisabledList();
}
