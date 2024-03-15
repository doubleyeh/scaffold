package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import com.mok.scaffold.modules.sys.vo.MenuVo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class MenuServiceImpl extends CurdServiceImpl<Menu, Long, MenuRepository> implements MenuService {

    private final MenuRepository repository;

    @Override
    public List<Menu> findNotHideList() {
        Iterable<Menu> list = repository.findAll();
        return StreamSupport.stream(list.spliterator(), false).filter(x -> !x.getHide()).collect(Collectors.toList());
    }

    @Override
    public List<MenuVo> findByRoleIds(List<Long> roleIds){
        if(CollectionUtils.isEmpty(roleIds)){
            return Collections.emptyList();
        }

        String sql = """ 
         select t1.*,t2.role_id from sys_menu as t1
         inner join sys_role_menu as t2 on t2.menu_id = t1.id
         where t2.role_id in (:roleIds) and t1.deleted = 0
        """;
        return jdbcClient.sql(sql)
                .param("roleIds",roleIds)
                .query(MenuVo.class)
                .list();
    }
}
