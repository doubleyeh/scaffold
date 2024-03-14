package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdService;
import com.mok.scaffold.modules.sys.dto.UserQueryDto;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.vo.UserVo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.lang.NonNull;

import java.util.Optional;

public interface UserService extends CurdService<User, Long> {

    Page<UserVo> selectPage(UserQueryDto dto, Sort sort, Pageable pageable);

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

    User addUser(User user);

    User updateUser(User user);

    Boolean updatePwd(User user);
}
