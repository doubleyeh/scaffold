package com.mok.scaffold.common.entity;

import java.io.Serializable;

import com.mok.scaffold.common.annotation.SnowFlakeId;
import com.mok.scaffold.config.SnowFlake;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Setter
@Getter
@ToString()
@EqualsAndHashCode()
@MappedSuperclass
public class AbstractBaseEntity implements Serializable {

    @Id
    @SnowFlakeId
    //@GenericGenerator(name = "snowFlakeIdGenerator", type = SnowFlake.class)
    //@GeneratedValue(generator = "snowFlakeIdGenerator")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

}
