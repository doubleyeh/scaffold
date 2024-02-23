package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.repository.MenuRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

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
}
