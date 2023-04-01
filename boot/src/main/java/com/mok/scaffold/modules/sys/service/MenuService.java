package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.vo.MenuVo;

import java.util.List;

public interface MenuService extends CurdService<Menu, Long> {

  List<Menu> findNotHideList();

  List<MenuVo> findUserMenuList(List<Long> roleIdList);
}
