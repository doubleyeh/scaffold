package com.mok.scaffold.common.security;

import com.mok.scaffold.common.AuthUtil;
import com.mok.scaffold.common.RedisConstant;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

@AllArgsConstructor
public class CustomizeLogoutHandler implements LogoutHandler {

  private final RedisTemplate<String, Object> redisTemplate;
  private final AuthUtil authUtil;

  @Override
  public void logout(
      HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
    String tokenHeader = request.getHeader(authUtil.getProperties().getHeader());
    String userName =
        authUtil.getUsername(tokenHeader.replace(authUtil.getProperties().getPrefix(), ""));

    if (StringUtils.isNotBlank(userName)) {
      redisTemplate
          .opsForValue()
          .set(RedisConstant.LOGIN_TOKEN + userName, "", 5, TimeUnit.SECONDS);
      redisTemplate
          .opsForValue()
          .set(
              RedisConstant.LOGIN_AUTHORITIES + userName,
              Collections.emptyList(),
              5,
              TimeUnit.SECONDS);
    }
  }
}
