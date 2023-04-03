package com.mok.scaffold.modules.sys.service;

import java.util.Optional;

import org.springframework.lang.NonNull;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.entity.User;

public interface UserService extends CurdService<User, Long> {

    /**
     * 根据用户名查找用户信息
     *
     * @param userName 用户名
     * @return 用户
     */
    Optional<User> findByUserName(@NonNull final String userName);

    /**
     * 根据手机号查找用户信息
     *
     * @param phone 手机号
     * @return 用户
     */
    Optional<User> findByPhone(@NonNull final String phone);

    User updateUser(User user);
}
