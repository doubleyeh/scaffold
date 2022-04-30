package com.mok.scaffold.common.entity;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.LocalDateTime;

/** 统一异常返回类 */
@Data
@Accessors(chain = true)
public class ErrorInfo implements Serializable {

  private int code;

  private String msg;

  private LocalDateTime time = LocalDateTime.now();

  public ErrorInfo() {
    this.code = HttpStatus.BAD_REQUEST.value();
  }
}
