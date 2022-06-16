package com.mok.scaffold.common.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mok.scaffold.common.Constant;
import com.mok.scaffold.modules.sys.entity.Role;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

@Data
@Accessors(chain = true)
public class LoginUser implements Serializable {
  private Long id;

  private String userName;

  private String password;

  private String nickName;

  private String phone;

  private Integer gender;

  private Integer state = 1;

  private List<Role> roles;

  @JsonIgnore
  public boolean isSuperAdmin() {
    return Constant.SUPER_ADMIN.equalsIgnoreCase(userName);
  }
}
