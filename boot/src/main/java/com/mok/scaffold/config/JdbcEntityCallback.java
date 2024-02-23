package com.mok.scaffold.config;

import com.mok.scaffold.common.entity.AbstractBaseEntity;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.relational.core.mapping.event.BeforeConvertCallback;
import org.springframework.data.relational.core.mapping.event.BeforeDeleteCallback;

import java.util.Objects;

@AllArgsConstructor
@Configuration
public class JdbcEntityCallback {

    private final SnowFlake snowFlake;

    @Bean
    public BeforeConvertCallback<AbstractBaseEntity> beforeConvertCallback(){
        return (entity)->{
            if(Objects.isNull(entity.getId())){
                try {
                    entity.setId(snowFlake.nextId());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return entity;
        };
    }
}
