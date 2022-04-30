package com.mok.scaffold.common.security;

import com.mok.scaffold.modules.sys.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@AllArgsConstructor
@Slf4j
@Component
public class ScaffoldUserDetailsService implements UserDetailsService {

  private final UserService userService;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    if (StringUtils.isBlank(username)) {
      log.info("登录用户：{} 不存在", username);
      throw new UsernameNotFoundException("登录用户：" + username + " 不存在");
    }

    // 查出密码
    Optional<LoginUser> user = userService.loadByUserName(username);
    if (!user.isPresent()) {
      log.info("登录用户：{} 不存在", username);
      throw new UsernameNotFoundException("登录用户" + username + "不存在");
    }

    LoginUser u = user.get();
    return new AuthUser().setUserInfo(u).setLoginTime(LocalDateTime.now());
  }
}
