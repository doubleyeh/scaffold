package com.mok.scaffold.modules.sys.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@EqualsAndHashCode
@ToString
@Data
public class UserInfoVo implements Serializable {

  private String userName;

  private String nickName;

  private String phone;

  /** 性别：0 女， 1男 */
  private Integer gender;
}
