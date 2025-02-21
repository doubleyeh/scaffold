package com.mok.scaffold.common.annotation;

import com.mok.scaffold.config.SnowFlake;
import org.hibernate.annotations.IdGeneratorType;
import org.hibernate.id.enhanced.Optimizer;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@IdGeneratorType( SnowFlake.class )
@Target({METHOD, FIELD})
@Retention(RUNTIME)
public @interface SnowFlakeId {
    Class<? extends Optimizer> optimizer() default Optimizer.class;
}
