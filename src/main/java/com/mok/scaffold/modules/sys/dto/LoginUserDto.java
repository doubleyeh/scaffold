package com.mok.scaffold.modules.sys.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class LoginUserDto implements Serializable {

  private String username;

  private String password;
}
