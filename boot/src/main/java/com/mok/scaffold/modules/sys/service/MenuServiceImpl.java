package com.mok.scaffold.modules.sys.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.MenuConvert;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import com.mok.scaffold.modules.sys.repository.RoleRepository;
import com.mok.scaffold.modules.sys.vo.MenuVo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MenuServiceImpl extends CurdServiceImpl<Menu, Long, MenuRepository> implements MenuService {

    private final MenuRepository repository;

    private final RoleRepository roleRepository;
    private final MenuConvert menuConvert;

    @Override
    public List<Menu> findNotHideList() {
        List<Menu> list = repository.findAll();
        return list.stream().filter(x -> !x.getHide()).collect(Collectors.toList());
    }

    @Override
    public List<MenuVo> findUserMenuList(List<Long> roleIdList) {
        List<Menu> list;
        if (CollectionUtils.isEmpty(roleIdList)) {
            list = Collections.emptyList();
        } else if (roleIdList.contains(Constant.ADMIN_ROLE_ID)) {
            list = this.findNotHideList();
        } else {
            // TODO 角色 关联菜单，找上级？
            List<Role> roleList = roleRepository.findAllById(roleIdList);
            list = new ArrayList<>();
            roleList.forEach(role -> list.addAll(role.getAuthorities()));
        }
        return menuConvert.toVoList(list);
    }
}
