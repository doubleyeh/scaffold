package com.mok.scaffold.config;

import com.google.common.util.concurrent.RateLimiter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RateLimiterConfig {

    @Value(value = "${scaffold.rate-num}")
    private Integer rateNum;

    @Bean
    public RateLimiter rateLimiter() {
        return RateLimiter.create(rateNum);
    }
}
