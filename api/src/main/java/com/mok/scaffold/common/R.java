package com.mok.scaffold.common;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;

@EqualsAndHashCode(callSuper = true)
@ToString
@Accessors(chain = true)
public class R<T> extends ResponseEntity<T> {

  private static final String DEFAULT_SUCCESS_MSG = "success";

  private final String message;

  /**
   * 0:成功, 400默认错误
   */
  private final int code;

  private R(@Nullable final T content, HttpStatus status, int code, String message) {
    super(content, status);
    this.code = code;
    this.message = message;
  }

  public static <T> R<T> success(final String message, final T data) {
    return new R<>(data, HttpStatus.OK, 0, message);
  }

  public static <T> R<T> success() {
    return new R<>(null, HttpStatus.OK, 0, DEFAULT_SUCCESS_MSG);
  }

  public static <T> R<T> success(final T data) {
    return success(DEFAULT_SUCCESS_MSG, data);
  }

  public static <T> R<T> error(final String message) {
    return new R<>(null, HttpStatus.OK, 400, message);
  }

  public static <T> R<T> error(int code, final String message) {
    return new R<>(null, HttpStatus.OK, code, message);
  }
}
