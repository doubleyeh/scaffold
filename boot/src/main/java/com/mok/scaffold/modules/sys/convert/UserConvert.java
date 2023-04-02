package com.mok.scaffold.modules.sys.convert;

import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserConvert {
  UserInfoVo toInfoVo(User user);
}
