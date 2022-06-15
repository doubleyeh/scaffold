package com.mok.scaffold.config;

import com.mok.scaffold.common.AuthUtil;
import com.mok.scaffold.common.security.*;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * @link {https://zhuanlan.zhihu.com/p/140942573}
 * @link {https://juejin.cn/post/7037014454067789860}
 */
@AllArgsConstructor
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

  /** 登录处理 */
  private final ScaffoldUserDetailsService userDetailsService;

  private final AuthUtil authUtil;

  private final RedisTemplate<String, Object> redisTemplate;

  /** 配置认证方式等 */
  @Override
  protected void configure(final AuthenticationManagerBuilder auth) throws Exception {
    auth.userDetailsService(userDetailsService).passwordEncoder(new BCryptPasswordEncoder());
  }

  @Override
  protected void configure(final HttpSecurity http) throws Exception {
    http.cors().and().csrf().disable();
    http.authorizeRequests()
        // 放行接口
        .antMatchers()
        .permitAll()
        .antMatchers("/actuator/*", "/actuator/shutdown")
        .hasIpAddress("127.0.0.1")
        // 除上面外的所有请求全部需要鉴权认证
        .anyRequest()
        .authenticated()
        .and()
        .addFilter(new JWTAuthenticationFilter(authenticationManager(), authUtil, redisTemplate))
        .addFilter(
            new JWTAuthorizationFilter(
                authenticationManager(), authUtil, redisTemplate, userDetailsService))
        .exceptionHandling()
        .authenticationEntryPoint(new JWTAuthenticationEntryPoint())
        .accessDeniedHandler(new JWTAccessDeineHandler())
        .and()
        .logout() // 退出
        .addLogoutHandler(new CustomizeLogoutHandler(redisTemplate, authUtil))
        .permitAll() // 允许所有用户
        .logoutSuccessHandler(new CustomizeLogoutSuccessHandler()); // 退出成功处理逻辑

    // 禁用缓存
    http.headers().cacheControl();
    // 关闭会话管理
    http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
  }
}
