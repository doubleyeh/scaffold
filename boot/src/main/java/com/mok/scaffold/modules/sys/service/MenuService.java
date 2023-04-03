package com.mok.scaffold.modules.sys.service;

import java.util.List;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.vo.MenuVo;

public interface MenuService extends CurdService<Menu, Long> {

    List<Menu> findNotHideList();

    List<MenuVo> findUserMenuList(List<Long> roleIdList);
}
