package com.mok.scaffold.common;

import java.lang.reflect.Method;
import java.util.Objects;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component(value = "redisKey")
public class RedisKeyGenerator implements KeyGenerator {
    @Override
    public @NonNull Object generate(@NonNull Object target, Method method, @NonNull Object... params) {
        StringBuilder sb = new StringBuilder();
        Cacheable ca = method.getAnnotation(Cacheable.class);
        if (Objects.nonNull(ca) && ca.value().length > 1) {
            sb.append(ca.value()[0]).append(":");
        }
        for (Object obj : params) {
            sb.append(obj.toString()).append(":");
        }
        return sb.toString();
    }
}
