package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.modules.sys.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends BaseRepository<User, Long> {

    /**
     * 根据用户名查找 用户
     *
     * @param username 用户
     * @return 用户
     */
    Optional<User> findByUsernameEquals(String username);

    /**
     * 根据手机号查找 用户
     *
     * @param phone 手机号
     * @return 用户
     */
    Optional<User> findByPhoneEquals(String phone);
}
