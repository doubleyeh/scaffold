package com.mok.scaffold.common.security;

import com.mok.scaffold.common.entity.ResultInfo;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 鉴权失败 */
public class JWTAuthenticationEntryPoint implements AuthenticationEntryPoint {
  @Override
  public void commence(
      HttpServletRequest request,
      HttpServletResponse response,
      AuthenticationException authException)
      throws IOException {

    ServletUtils.render(
        request, response, ResultInfo.fail(HttpStatus.UNAUTHORIZED, "您还未登录或登录已超时，请先登录"));
  }
}
