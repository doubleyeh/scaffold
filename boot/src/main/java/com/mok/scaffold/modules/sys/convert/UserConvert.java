package com.mok.scaffold.modules.sys.convert;

import org.mapstruct.Mapper;

import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;

@Mapper(componentModel = "spring")
public interface UserConvert {
    UserInfoVo toInfoVo(User user);
}
