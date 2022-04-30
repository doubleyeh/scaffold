package com.mok.scaffold.common.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.security.core.GrantedAuthority;

@AllArgsConstructor
@Data
@Accessors(chain = true)
public class ScaffoldAuthority implements GrantedAuthority {

  private String value;

  @Override
  public String getAuthority() {
    return value;
  }
}
