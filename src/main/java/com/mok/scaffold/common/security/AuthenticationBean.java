package com.mok.scaffold.common.security;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class AuthenticationBean implements Serializable {
  private String username;
  private String password;
}
