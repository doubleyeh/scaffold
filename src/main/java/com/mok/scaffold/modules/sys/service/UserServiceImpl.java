package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.security.LoginUser;
import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.UserConvert;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl extends CurdServiceImpl<User, Long, UserRepository>
    implements UserService {

  private final UserRepository userRepository;

  private final UserConvert userConvert;

  /**
   * 根据用户名查找用户信息
   *
   * @param userName 用户名
   * @return 用户
   */
  @Override
  public Optional<User> findByUserName(@NonNull String userName) {
    return userRepository.findByUserNameEquals(userName);
  }

  @Override
  public Optional<LoginUser> loadByUserName(@NonNull String userName) {
    Optional<User> opt = this.findByUserName(userName);
    if (opt.isPresent()) {
      LoginUser loginUser = userConvert.convert(opt.get());
      return Optional.of(loginUser);
    }
    return Optional.empty();
  }

  /**
   * 根据手机号查找用户信息
   *
   * @param phone 手机号
   * @return 用户
   */
  @Override
  public Optional<User> findByPhone(@NonNull String phone) {
    return userRepository.findByPhoneEquals(phone);
  }
}
