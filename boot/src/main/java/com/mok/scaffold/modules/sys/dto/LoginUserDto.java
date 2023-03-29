package com.mok.scaffold.modules.sys.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
public class LoginUserDto implements Serializable {

  private String username;

  private String password;
}
