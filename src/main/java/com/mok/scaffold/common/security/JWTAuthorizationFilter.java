package com.mok.scaffold.common.security;

import com.mok.scaffold.common.JwtProperties;
import com.mok.scaffold.common.JwtTokenUtils;
import com.mok.scaffold.common.RedisConstant;
import com.mok.scaffold.common.entity.ResultInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/** 权限验证 */
@SuppressWarnings("unchecked")
public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

  private final JwtTokenUtils jwtTokenUtils;
  private final RedisTemplate<String, Object> redisTemplate;

  public JWTAuthorizationFilter(
      AuthenticationManager authenticationManager,
      JwtTokenUtils jwtTokenUtils,
      RedisTemplate<String, Object> redisTemplate) {
    super(authenticationManager);
    this.jwtTokenUtils = jwtTokenUtils;
    this.redisTemplate = redisTemplate;
  }

  @Override
  protected void doFilterInternal(
      HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    JwtProperties jwtProperties = jwtTokenUtils.getProperties();
    String tokenHeader = request.getHeader(jwtProperties.getHeader());
    // 如果请求头中没有Authorization信息则直接放行了
    if (tokenHeader == null || !tokenHeader.startsWith(jwtProperties.getPrefix())) {
      chain.doFilter(request, response);
      return;
    }

    String token = tokenHeader.replace(jwtProperties.getPrefix(), "");
    String username = jwtTokenUtils.getUsername(token);
    String redisToken =
        (String) redisTemplate.opsForValue().get(RedisConstant.LOGIN_TOKEN + username);
    boolean expired1 = jwtTokenUtils.isExpiration(token);
    boolean expired2 = Objects.isNull(redisToken);
    if ((expired1 || expired2) && !token.equals(redisToken)) {
      ServletUtils.render(
          request, response, ResultInfo.fail(HttpStatus.UNAUTHORIZED, "登录已超时，请重新登录"));
      return;
    }

    // 如果请求头中有token，则进行解析，并且设置认证信息
    SecurityContextHolder.getContext().setAuthentication(getAuthentication(username));
    super.doFilterInternal(request, response, chain);
  }

  /**
   * 这里从token中获取用户信息并新建一个token
   *
   * @param username 用戶名
   * @return 权限验证
   */
  private UsernamePasswordAuthenticationToken getAuthentication(String username) {
    if (StringUtils.isNotBlank(username)) {
      Collection<LinkedHashMap<String, String>> authorities =
          (Collection<LinkedHashMap<String, String>>)
              redisTemplate.opsForValue().get(RedisConstant.LOGIN_AUTHORITIES + username);
      if (Objects.isNull(authorities) || authorities.isEmpty()) {
        return null;
      }
      List<GrantedAuthority> grantedAuthorities =
          authorities.stream()
              .map(x -> new ScaffoldAuthority(x.get("value")))
              .collect(Collectors.toList());

      return new UsernamePasswordAuthenticationToken(username, null, grantedAuthorities);
    }
    return null;
  }
}
