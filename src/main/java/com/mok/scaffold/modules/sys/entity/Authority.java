package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.entity.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;
import org.springframework.security.core.GrantedAuthority;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

/** 权限-菜单 */
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Authority.TABLE_NAME)
@Where(clause = Constant.JPA_WHERE_CLAUSE)
@Entity
public class Authority extends BaseEntity implements GrantedAuthority {
  protected static final String TABLE_NAME = "sys_authority";

  @Column(length = 20)
  @Length(max = 20, message = "{sys.authority.max.length}")
  @NotBlank(message = "{sys.authority.not_empty}")
  private String name;

  @Column(nullable = false)
  private Long parentId = 0L;

  /** 权限编码 唯一 */
  @Column(nullable = false, unique = true, length = 50)
  private String code;

  @Column(length = 50)
  private String path;

  /** 图标 */
  @Column(length = 200)
  private String icon;

  /** 类型： 0菜单，1按钮 */
  @Column(length = 2)
  private Integer type = 0;

  /** 禁用 启用 */
  private Boolean disabled;

  /** asc */
  @Column(length = 4)
  private Integer sort = 0;

  // 循环引用
  //  @ManyToMany(fetch = FetchType.LAZY)
  //  @JoinTable(
  //      name = "sys_role_authority",
  //      joinColumns = {@JoinColumn(name = "authority_id")},
  //      inverseJoinColumns = {@JoinColumn(name = "role_id")})
  //  private List<Role> roles;

  @Override
  public String getAuthority() {
    return code;
  }
}
