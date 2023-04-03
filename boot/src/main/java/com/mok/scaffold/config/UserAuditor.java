package com.mok.scaffold.config;

import java.util.Objects;
import java.util.Optional;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;

import cn.dev33.satoken.stp.StpUtil;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class UserAuditor implements AuditorAware<String> {
    @Override
    public @NonNull Optional<String> getCurrentAuditor() {
        Object username = StpUtil.getLoginId();
        if (Objects.isNull(username)) {
            return Optional.empty();
        }
        return Optional.of(username.toString());
    }
}
