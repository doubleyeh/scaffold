package com.mok.scaffold.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.mok.scaffold.common.Constant;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class ResultInfo implements Serializable {

  private int code;

  private String message;

  private Object data;

  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @DateTimeFormat(pattern = Constant.FMT_YMD_HMS)
  @JsonFormat(pattern = Constant.FMT_YMD_HMS)
  private LocalDateTime time = LocalDateTime.now();

  public static ResultInfo ok() {
    return ok("");
  }

  public static ResultInfo ok(Object body) {
    return ok("OK", body);
  }

  public static ResultInfo ok(String msg, Object body) {
    return new ResultInfo(HttpStatus.OK.value(), msg, body);
  }

  public static ResultInfo fail(String msg) {
    return fail(HttpStatus.BAD_REQUEST, msg);
  }

  public static ResultInfo fail(HttpStatus status, String msg) {
    return new ResultInfo(status.value(), msg, "");
  }

  public ResultInfo() {}

  public ResultInfo(int code, String msg, Object body) {
    this.code = code;
    this.message = msg;
    this.data = body;
  }
}
