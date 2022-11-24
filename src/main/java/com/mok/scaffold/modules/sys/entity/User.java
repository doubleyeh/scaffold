package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.entity.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = User.TABLE_NAME)
@Where(clause = Constant.JPA_WHERE_CLAUSE)
@Entity
public class User extends BaseEntity {
  public static final String CACHE_NAME = "user";
  protected static final String TABLE_NAME = "sys_user";

  @Column(length = 64)
  @Length(max = 50, message = "{sys.user.username.length}")
  @NotEmpty(message = "{sys.user.username.empty}")
  private String userName;

  @Column(length = 64)
  @Length(max = 64, message = "{sys.user.password.length}")
  @NotEmpty(message = "{sys.user.password.empty}")
  private String password;

  @Column(length = 20)
  @Length(max = 20, message = "{sys.user.nickName.length}")
  @NotEmpty(message = "{sys.user.nickName.empty}")
  private String nickName;

  @Column(length = 20)
  @Length(max = 64, message = "{sys.user.phone.length}")
  @NotEmpty(message = "{sys.user.phone.empty}")
  private String phone;

  /** 性别：0 女， 1男 */
  @Column(length = 1)
  private Integer gender;

  /** 状态：0 禁用, 1正常 */
  @Column(length = 1, nullable = false)
  private Integer state = 1;

  @Column(length = 32, nullable = false)
  private String slat;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "sys_user_role",
      joinColumns = {@JoinColumn(name = "user_id")},
      inverseJoinColumns = {@JoinColumn(name = "role_id")})
  private List<Role> roles;
}
