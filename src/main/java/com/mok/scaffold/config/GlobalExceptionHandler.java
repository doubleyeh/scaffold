// package com.mok.scaffold.config;
//
// import io.jsonwebtoken.ExpiredJwtException;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.http.HttpStatus;
// import org.springframework.validation.BindingResult;
// import org.springframework.validation.FieldError;
// import org.springframework.web.bind.MethodArgumentNotValidException;
// import org.springframework.web.bind.annotation.ControllerAdvice;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.bind.annotation.ResponseBody;
// import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
//
// import java.util.ArrayList;
// import java.util.List;
//
// @Slf4j
// @ControllerAdvice
// public class GlobalExceptionHandler {
//
//  /**
//   * Validated验证失败异常
//   *
//   * @param e 异常
//   * @return 返回错误信息
//   */
//  @ExceptionHandler(value = MethodArgumentNotValidException.class)
//  @ResponseBody
//  public ErrorInfo jsonErrorHandler(MethodArgumentNotValidException e) {
//    BindingResult br = e.getBindingResult();
//    List<FieldError> fieldErrors = br.getFieldErrors();
//    List<String> strings = new ArrayList<>(fieldErrors.size());
//    for (FieldError fe : fieldErrors) {
//      strings.add(fe.getDefaultMessage());
//    }
//    String msg = String.join(",", strings);
//
//    log.error("Validated验证失败异常:{}", msg);
//    return new ErrorInfo().setMsg(msg);
//  }
//
//  /**
//   * 参数错误
//   *
//   * @param e 异常
//   * @return 错误信息
//   */
//  @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
//  @ResponseBody
//  public ErrorInfo missArgHandler(MethodArgumentTypeMismatchException e) {
//    log.error("参数错误:{}", e.getLocalizedMessage());
//    return new ErrorInfo().setMsg("参数错误");
//  }
//
//  @ExceptionHandler(value = ExpiredJwtException.class)
//  @ResponseBody
//  public ErrorInfo expiredJwtExceptionHandler(ExpiredJwtException e) {
//    log.error("Validated验证失败异常:", e);
//    return new ErrorInfo().setCode(HttpStatus.UNAUTHORIZED.value()).setMsg("登录已超时,请重新登录");
//  }
//
//  /**
//   * 未找到记录 回返回两个结果？
//   *
//   * @param e 异常
//   * @return 错误信息
//   */
//  // @ExceptionHandler(value = EntityNotFoundException.class)
//  // @ResponseBody
//  // public ErrorInfo notFoundHandler(EntityNotFoundException e) {
//  //  log.error(e.getLocalizedMessage());
//  //  return new ErrorInfo().setMsg("未找到记录");
//  // }
// }
