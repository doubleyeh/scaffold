package com.mok.scaffold.modules.sys.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.mok.scaffold.common.constant.Sys;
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
        } else {
            list = this.findNotHideList();
            if (!roleIdList.contains(Sys.ADMIN_ROLE_ID)) {
                List<Role> roleList = roleRepository.findAllById(roleIdList);
                List<Menu> tempList = new ArrayList<>();
                roleList.forEach(role -> tempList.addAll(role.getAuthorities()));
                Set<Menu> result = new HashSet<>(list.size());

                filterAllMenus(list, tempList, result);
                list = new ArrayList<>(result);
            }
        }
        return menuConvert.toVoList(list);
    }

    /**
     * 找出权限菜单中的所有父级菜单
     * @param list 所有菜单
     * @param myMenus 权限菜单
     * @param result 结果菜单
     */
    private static void filterAllMenus(List<Menu> list, List<Menu> myMenus, final Set<Menu> result){
        for (Menu m : myMenus){
            result.add(m);
            if(Objects.isNull(m.getParentId()) || Objects.equals(0L, m.getParentId())){
                continue;
            }

            Optional<Menu> p = list.stream().filter(x->Objects.equals(m.getParentId(), x.getId())).findFirst();
            if(!p.isPresent()){
                continue;
            }

            result.add(p.get());
            filterAllMenus(list, Collections.singletonList(p.get()), result);
        }
    }
}
