package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.DeptConvert;
import com.mok.scaffold.modules.sys.entity.Dept;
import com.mok.scaffold.modules.sys.repository.DeptRepository;
import com.mok.scaffold.modules.sys.vo.DeptVo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class DeptServiceImpl extends CurdServiceImpl<Dept, Long, DeptRepository> implements DeptService {

    private final DeptRepository repository;

    private final DeptConvert deptConvert;

    public DeptServiceImpl(DeptRepository repository, DeptConvert deptConvert) {
        this.repository = repository;
        this.deptConvert = deptConvert;
    }

    @Override
    public List<DeptVo> findDeptTreeList() {
        Iterable<Dept> list = repository.findAll();
        return deptConvert
            .toVoList(StreamSupport.stream(list.spliterator(), false).filter(x -> Objects.equals(0, x.getDeleted())).collect(Collectors.toList()));
    }
}
