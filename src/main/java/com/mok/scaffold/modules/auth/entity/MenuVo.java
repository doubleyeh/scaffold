package com.mok.scaffold.modules.auth.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/** 权限-菜单 */
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class MenuVo implements Serializable, Comparable<MenuVo> {

  private Long id;

  private Long parentId = 0L;

  private String name;

  private String path;

  private String component;

  private String metaIcon;

  private String metaTitle;

  @JsonIgnore private Boolean cache;

  private Boolean noCache;

  /** 类型： 0菜单，1按钮 */
  private Integer type = 0;

  private Integer sort = 0;

  private List<MenuVo> children;

  @Override
  public int compareTo(final MenuVo o) {
    if (Objects.isNull(o) || Objects.isNull(o.getSort()) || Objects.isNull(sort)) return 0;
    return sort.compareTo(o.getSort());
  }
}
