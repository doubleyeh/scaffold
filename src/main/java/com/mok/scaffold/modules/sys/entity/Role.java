package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.entity.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Role.TABLE_NAME)
@Where(clause = Constant.JPA_WHERE_CLAUSE)
@Entity
public class Role extends BaseEntity {
  protected static final String TABLE_NAME = "sys_role";

  @Column(length = 50)
  @Length(max = 50, message = "{sys.role.max.length}")
  @NotBlank(message = "{sys.role.not_empty}")
  private String roleName;

  /** 禁用 启用 */
  private Boolean disabled;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
      name = "sys_role_authority",
      joinColumns = {@JoinColumn(name = "role_id")},
      inverseJoinColumns = {@JoinColumn(name = "authority_id")})
  private List<Authority> authorities;
}
