package com.mok.scaffold.modules.sys.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.MenuConvert;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import com.mok.scaffold.modules.sys.vo.MenuVo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MenuServiceImpl extends CurdServiceImpl<Menu, Long, MenuRepository> implements MenuService {

    private final MenuRepository repository;

    private final MenuConvert menuConvert;

    @Override
    public List<Menu> findNotHideList() {
        List<Menu> list = repository.findAll();
        return list.stream().filter(x -> !x.getHide()).collect(Collectors.toList());
    }

    @Override
    public List<MenuVo> findUserMenuList(List<Long> roleIdList) {
        List<Menu> list = this.findNotHideList();
        return menuConvert.toVoList(list);
    }
}
