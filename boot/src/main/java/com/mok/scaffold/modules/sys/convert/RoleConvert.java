package com.mok.scaffold.modules.sys.convert;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.vo.RoleMiniVo;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleConvert {

    List<RoleMiniVo> toVoList(List<Role> list);
}
