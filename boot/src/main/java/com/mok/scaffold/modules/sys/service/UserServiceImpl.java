package com.mok.scaffold.modules.sys.service;

import java.util.Objects;
import java.util.Optional;

import org.apache.logging.log4j.util.Strings;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.repository.UserRepository;

import cn.dev33.satoken.secure.BCrypt;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl extends CurdServiceImpl<User, Long, UserRepository> implements UserService {

    private final UserRepository userRepository;

    /**
     * 根据用户名查找用户信息
     *
     * @param userName 用户名
     * @return 用户
     */
    @Override
    public Optional<User> findByUserName(@NonNull final String userName) {
        return userRepository.findByUserNameEquals(userName);
    }

    /**
     * 根据手机号查找用户信息
     *
     * @param phone 手机号
     * @return 用户
     */
    @Override
    public Optional<User> findByPhone(@NonNull final String phone) {
        return userRepository.findByPhoneEquals(phone);
    }

    @Override
    public User updateUser(User user) {
        User old = get(user.getId()).orElse(null);
        if (Objects.isNull(old)) {
            throw new RuntimeException("用户不存在");
        }
        if (Strings.isNotBlank(user.getPassword())) {
            old.setPassword(BCrypt.hashpw(user.getPassword()));
        }
        old.setPhone(user.getPhone());
        old.setGender(user.getGender());
        old.setState(user.getState());
        old.setNickName(user.getNickName());
        old.setDept(user.getDept());

        return update(old);
    }
}
