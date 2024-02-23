package com.mok.scaffold.common.entity;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.data.annotation.Id;

@Setter
@Getter
@ToString()
@EqualsAndHashCode()
public class AbstractBaseEntity implements Serializable {

    @Id
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

}
