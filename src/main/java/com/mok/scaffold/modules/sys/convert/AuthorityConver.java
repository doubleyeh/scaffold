package com.mok.scaffold.modules.sys.convert;

import com.mok.scaffold.modules.auth.entity.MenuVo;
import com.mok.scaffold.modules.sys.entity.Authority;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorityConver {

  MenuVo convert(Authority authority);
}
