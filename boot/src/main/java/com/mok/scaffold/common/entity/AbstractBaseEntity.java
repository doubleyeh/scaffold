package com.mok.scaffold.common.entity;

import java.io.Serializable;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString()
@EqualsAndHashCode()
@MappedSuperclass
public class AbstractBaseEntity implements Serializable {

    @Id
    @GenericGenerator(name = "snowFlakeIdGenerator", strategy = "com.mok.scaffold.config.SnowFlake")
    @GeneratedValue(generator = "snowFlakeIdGenerator")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
