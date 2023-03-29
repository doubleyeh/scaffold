package com.mok.scaffold.common;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.http.HttpEntity;
import org.springframework.lang.Nullable;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
@Accessors(chain = true)
public class Response<T> extends HttpEntity<T> {

  private static final String DEFAULT_SUCCESS_MSG = "success";

  private final boolean status;

  private final String message;

  private Response(final boolean status, final String message, @Nullable final T content) {
    super(content, null);
    this.status = status;
    this.message = message;
  }

  public static <T> Response<T> success(final String message, final T data) {
    return new Response<>(true, message, data);
  }

  public static <T> Response<T> success() {
    return new Response<>(true, DEFAULT_SUCCESS_MSG, null);
  }

  public static <T> Response<T> success(final T data) {
    return success(DEFAULT_SUCCESS_MSG, data);
  }

  public static <T> Response<T> error(final String message) {
    return error(false, message);
  }

  public static <T> Response<T> error(final boolean status, final String message) {
    return new Response<>(status, message, null);
  }
}
