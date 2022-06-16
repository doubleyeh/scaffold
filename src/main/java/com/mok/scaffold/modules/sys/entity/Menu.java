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
@Table(name = Menu.TABLE_NAME)
@Where(clause = Constant.JPA_WHERE_CLAUSE)
@Entity
public class Menu extends BaseEntity implements GrantedAuthority {
  protected static final String TABLE_NAME = "sys_menu";

  @Column(length = 20)
  @Length(max = 20, message = "{sys.menu.max.length}")
  @NotBlank(message = "{sys.menu.not_empty}")
  private String name;

  @Column(nullable = false)
  private Long parentId = 0L;

  /** 权限编码 唯一 */
  @Column(nullable = false, unique = true, length = 50)
  private String code;

  @Column(length = 50)
  private String path;

  @Column(length = 50)
  private String component;

  /** 图标 */
  @Column(length = 200)
  private String metaIcon;

  /** 显示名称 */
  @Column(length = 30)
  private String metaTitle;

  /** 是否缓存 */
  private Boolean cache;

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
  //      name = "sys_role_menu",
  //      joinColumns = {@JoinColumn(name = "menu_id")},
  //      inverseJoinColumns = {@JoinColumn(name = "role_id")})
  //  private List<Role> roles;

  @Override
  public String getAuthority() {
    return code;
  }
}
