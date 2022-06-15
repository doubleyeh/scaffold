package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Menu;

import java.util.List;

public interface MenuService extends CurdService<Menu, Long> {

  List<Menu> findNotDisabledList();
}
