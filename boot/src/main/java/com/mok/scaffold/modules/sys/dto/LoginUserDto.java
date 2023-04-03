package com.mok.scaffold.modules.sys.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class LoginUserDto implements Serializable {

    private String username;

    private String password;
}
