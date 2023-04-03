package com.mok.scaffold.modules.sys.convert;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.vo.MenuVo;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MenuConvert {

    List<MenuVo> toVoList(List<Menu> list);
}
