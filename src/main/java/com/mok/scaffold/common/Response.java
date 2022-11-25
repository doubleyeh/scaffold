package com.mok.scaffold.common;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.lang.Nullable;

import java.io.Serializable;

@Data
@ToString
@Accessors(chain = true)
public class Response<T> implements Serializable {

    private final static String DEFAULT_SUCCESS_MSG = "success";
    
    private final int code;

    private final String message;

    @Nullable
    private final T content;

    private Response(int code, String message, @Nullable T content){
        this.code = code;
        this.message = message;
        this.content = content;
    }

    public static <T> Response<T> success(String message, T data){
        return new Response<>(200, message, data);
    }

    public static <T> Response<T> success(){
        return new Response<>(200, DEFAULT_SUCCESS_MSG, null);
    }

    public static <T> Response<T> success(String message){
        return new Response<>(200, DEFAULT_SUCCESS_MSG, null);
    }

    public static <T> Response<T> success(T data){
        return success(DEFAULT_SUCCESS_MSG, data);
    }

    public static <T> Response<T> error(String message){
        return error(400, message);
    }

    public static <T> Response<T> error(int code, String message){
        return new Response<>(code, message, null);
    }


}
