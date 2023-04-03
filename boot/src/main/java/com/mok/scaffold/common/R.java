package com.mok.scaffold.common;

import java.io.Serializable;

import org.springframework.lang.Nullable;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode(callSuper = false)
@ToString
@Getter
@Setter
public class R<T> implements Serializable {

    private static final String DEFAULT_SUCCESS_MSG = "success";

    private final T body;

    private final String message;

    /**
     * 0:成功, 400默认错误
     */
    private final int code;

    private R(@Nullable T body, int code, String message) {
        this.body = body;
        this.code = code;
        this.message = message;
    }

    public static <T> R<T> success(final String message, final T data) {
        return new R<>(data, 0, message);
    }

    public static <T> R<T> success() {
        return new R<>(null, 0, DEFAULT_SUCCESS_MSG);
    }

    public static <T> R<T> success(final T data) {
        return success(DEFAULT_SUCCESS_MSG, data);
    }

    public static <T> R<T> error(final String message) {
        return new R<>(null, 400, message);
    }

    public static <T> R<T> error(int code, final String message) {
        return new R<>(null, code, message);
    }
}
