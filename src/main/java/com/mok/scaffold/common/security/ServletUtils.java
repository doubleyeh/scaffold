package com.mok.scaffold.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ServletUtils {
  /**
   * 渲染到客户端
   *
   * @param object 待渲染的实体类，会自动转为json
   */
  public static void render(HttpServletRequest request, HttpServletResponse response, Object object)
      throws IOException {
    // 允许跨域
    response.setHeader("Access-Control-Allow-Origin", "*");
    // 允许自定义请求头token(允许head跨域)
    response.setHeader(
        "Access-Control-Allow-Headers",
        "token, Accept, Origin, X-Requested-With, Content-Type, Last-Modified");
    response.setCharacterEncoding(StandardCharsets.UTF_8.displayName());
    response.setHeader("Content-type", MediaType.APPLICATION_JSON_VALUE);

    ObjectMapper objectMapper = new ObjectMapper();
    String val = objectMapper.writeValueAsString(object);
    response.getWriter().print(val);
  }
}
