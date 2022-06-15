package com.mok.scaffold.common.security;

import com.mok.scaffold.common.AuthUtil;
import com.mok.scaffold.common.JwtProperties;
import com.mok.scaffold.common.RedisConstant;
import com.mok.scaffold.common.entity.ResultInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/** 权限验证 */
@SuppressWarnings("unchecked")
public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

  private final AuthUtil authUtil;
  private final RedisTemplate<String, Object> redisTemplate;

  private final ScaffoldUserDetailsService userDetailsService;

  public JWTAuthorizationFilter(
          final AuthenticationManager authenticationManager,
          final AuthUtil authUtil,
          final RedisTemplate<String, Object> redisTemplate,
          final ScaffoldUserDetailsService userDetailsService) {
    super(authenticationManager);
    this.authUtil = authUtil;
    this.redisTemplate = redisTemplate;
    this.userDetailsService = userDetailsService;
  }

  @Override
  protected void doFilterInternal(
          final HttpServletRequest request, final HttpServletResponse response, final FilterChain chain)
      throws IOException, ServletException {
    final JwtProperties jwtProperties = authUtil.getProperties();
    final String tokenHeader = request.getHeader(jwtProperties.getHeader());
    // 如果请求头中没有Authorization信息则直接放行了
    if (tokenHeader == null || !tokenHeader.startsWith(jwtProperties.getPrefix())) {
      chain.doFilter(request, response);
      return;
    }

    final String token = StringUtils.trim(tokenHeader.replace(jwtProperties.getPrefix(), ""));
    final String username = authUtil.getUsername(token);
    final String redisToken =
        (String) redisTemplate.opsForValue().get(RedisConstant.LOGIN_TOKEN + username);
    final boolean expired1 = authUtil.isExpiration(token);
    final boolean expired2 = Objects.isNull(redisToken);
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
  private UsernamePasswordAuthenticationToken getAuthentication(final String username) {
    if (StringUtils.isNotBlank(username)) {
      final Collection<LinkedHashMap<String, String>> authorities =
          (Collection<LinkedHashMap<String, String>>)
              redisTemplate.opsForValue().get(RedisConstant.LOGIN_AUTHORITIES + username);
      final List<GrantedAuthority> grantedAuthorities;

      // 重新授权后被情况，需重新差数据库并写入缓存
      if (Objects.isNull(authorities)) {
        final UserDetails ud = userDetailsService.loadUserByUsername(username);
        if (Objects.nonNull(ud) && Objects.nonNull(ud.getAuthorities())) {
          grantedAuthorities = (List<GrantedAuthority>) ud.getAuthorities();
          redisTemplate
              .opsForValue()
              .set(
                  RedisConstant.LOGIN_AUTHORITIES + username,
                  grantedAuthorities,
                  authUtil.getExpiredSecond(),
                  TimeUnit.SECONDS);
        } else {
          grantedAuthorities = Collections.emptyList();
        }
      } else {
        grantedAuthorities =
            authorities.stream()
                .map(x -> new ScaffoldAuthority(x.get("value")))
                .collect(Collectors.toList());
      }

      return new UsernamePasswordAuthenticationToken(username, null, grantedAuthorities);
    }
    return null;
  }
}
