package com.mok.scaffold.common.entity;

import java.io.Serializable;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonFormat;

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
