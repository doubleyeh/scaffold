package com.mok.scaffold.modules.sys.convert;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;

import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;
import com.mok.scaffold.modules.sys.vo.UserVo;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserConvert {

    @Mapping(ignore = true, target = "loginTime")
    UserInfoVo toInfoVo(User user);

    @IterableMapping(elementTargetType = UserVo.class)
    List<UserVo> toVoList(List<User> user);
}
