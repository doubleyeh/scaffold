package com.mok.scaffold.modules.sys.convert;

import com.mok.scaffold.common.security.LoginUser;
import com.mok.scaffold.modules.sys.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserConver {

  LoginUser convert(User user);
}
