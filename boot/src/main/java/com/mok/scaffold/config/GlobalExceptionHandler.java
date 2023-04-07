package com.mok.scaffold.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.mok.scaffold.common.R;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Validated验证失败异常
     *
     * @param e 异常
     * @return 返回错误信息
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    @ResponseBody
    public R<String> jsonErrorHandler(MethodArgumentNotValidException e) {
        BindingResult br = e.getBindingResult();
        List<FieldError> fieldErrors = br.getFieldErrors();
        List<String> strings = new ArrayList<>(fieldErrors.size());
        for (FieldError fe : fieldErrors) {
            strings.add(fe.getDefaultMessage());
        }
        String msg = String.join(",", strings);

        log.error("Validated验证失败异常:{}", msg);
        return R.error(msg);
    }

    /**
     * 参数错误
     *
     * @param e 异常
     * @return 错误信息
     */
    @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
    @ResponseBody
    public R<String> missArgHandler(MethodArgumentTypeMismatchException e) {
        log.error("参数错误:{}", e.getLocalizedMessage());
        return R.error("参数错误");
    }

    @ExceptionHandler(value = NotLoginException.class)
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    public ResponseEntity<String> notLogin(NotLoginException e) {
        log.error("未登录:{}", e.getLocalizedMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @ExceptionHandler(value = NotPermissionException.class)
    @ResponseStatus(code = HttpStatus.OK)
    public ResponseEntity<String> noPerm(NotPermissionException e) {
        log.error("无权限:", e);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public R<String> missArgHandler(Exception e) {
        log.error("服务器错误:", e);
        return R.error("服务器错误");
    }
}
