package com.mok.scaffold.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.common.entity.ErrorInfo;
import com.mok.scaffold.common.entity.ResultInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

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
    if (Objects.nonNull(object)) {
      if (object.getClass().getName().equals(ResultInfo.class.getName())) {
        ResultInfo info = (ResultInfo) object;
        if (info.getCode() != HttpStatus.OK.value()) {
          response.setStatus(info.getCode());
        }
      } else if (object.getClass().getName().equals(ErrorInfo.class.getName())) {
        ErrorInfo info = (ErrorInfo) object;
        if (info.getCode() != HttpStatus.OK.value()) {
          response.setStatus(info.getCode());
        }
      }
    }

    ObjectMapper objectMapper = new ObjectMapper();
    String val = objectMapper.writeValueAsString(object);
    response.getWriter().print(val);
  }
}
