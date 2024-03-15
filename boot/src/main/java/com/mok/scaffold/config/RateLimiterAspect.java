package com.mok.scaffold.config;

import com.google.common.util.concurrent.RateLimiter;
import lombok.AllArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@AllArgsConstructor
public class RateLimiterAspect {

    private final RateLimiter rateLimiter;

    @Around("@annotation(com.mok.scaffold.common.annotation.RateLimited) || @within(org.springframework.web.bind.annotation.RestController)")
    public Object rateLimit(ProceedingJoinPoint joinPoint) throws Throwable {
        if (rateLimiter.tryAcquire()) {
            return joinPoint.proceed(); // 执行原方法
        } else {
            throw new RuntimeException("系统繁忙，请稍后重试"); // 限流处理
        }
    }
}
