package com.mok.scaffold.modules.sys.convert;

import java.util.List;

import org.mapstruct.Mapper;

import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;
import com.mok.scaffold.modules.sys.vo.UserVo;

@Mapper(componentModel = "spring")
public interface UserConvert {
    UserInfoVo toInfoVo(User user);

    List<UserVo> toVoList(List<User> user);
}
