package com.mok.scaffold.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.common.JwtTokenUtils;
import com.mok.scaffold.common.RedisConstant;
import com.mok.scaffold.common.entity.ResultInfo;
import com.mok.scaffold.common.entity.TokenBean;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/** 登录验证 */
@AllArgsConstructor
public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

  private final AuthenticationManager authenticationManager;

  private final JwtTokenUtils jwtTokenUtils;

  private final RedisTemplate<String, Object> redisTemplate;

  @Override
  public Authentication attemptAuthentication(
      HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {

    // 从输入流中获取到登录的信息
    try {
      AuthenticationBean loginUser =
          new ObjectMapper().readValue(request.getInputStream(), AuthenticationBean.class);
      return authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
              loginUser.getUsername(), loginUser.getPassword(), new ArrayList<>()));
    } catch (IOException e) {
      e.printStackTrace();
      return null;
    }
  }

  // 成功验证后调用的方法
  // 如果验证成功，就生成token并返回
  @Override
  protected void successfulAuthentication(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain chain,
      Authentication authResult)
      throws IOException {

    // 查看源代码会发现调用getPrincipal()方法会返回一个实现了`UserDetails`接口的对象
    // 所以就是JwtUser啦
    AuthUser jwtUser = (AuthUser) authResult.getPrincipal();

    String token = jwtTokenUtils.generateToken(jwtUser.getUsername());
    TokenBean tokenBean =
        new TokenBean()
            .setToken(token)
            .setExpirationTime(LocalDateTime.now().minusSeconds(jwtTokenUtils.getExpiredSecond()));

    // 返回创建成功的token
    // 但是这里创建的token只是单纯的token
    // 按照jwt的规定，最后请求的格式应该是 `Bearer token`
    // response.setHeader("token", JwtTokenUtils.TOKEN_PREFIX + token);
    ServletUtils.render(request, response, ResultInfo.ok(tokenBean));

    // 存redis
    redisTemplate
        .opsForValue()
        .set(
            RedisConstant.LOGIN_TOKEN + jwtUser.getUsername(),
            token,
            jwtTokenUtils.getExpiredSecond(),
            TimeUnit.SECONDS);
    redisTemplate
        .opsForValue()
        .set(
            RedisConstant.LOGIN_AUTHORITIES + jwtUser.getUsername(),
            jwtUser.getAuthorities(),
            jwtTokenUtils.getExpiredSecond(),
            TimeUnit.SECONDS);
  }

  // 这是验证失败时候调用的方法
  @Override
  protected void unsuccessfulAuthentication(
      HttpServletRequest request, HttpServletResponse response, AuthenticationException failed)
      throws IOException {
    ServletUtils.render(request, response, ResultInfo.fail("用户不存在或登录密码错误"));
  }
}
