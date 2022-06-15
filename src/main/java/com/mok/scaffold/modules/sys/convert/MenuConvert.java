package com.mok.scaffold.modules.sys.convert;

import com.mok.scaffold.modules.auth.entity.MenuVo;
import com.mok.scaffold.modules.sys.entity.Menu;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MenuConvert {

  MenuVo convert(Menu menu);
}
