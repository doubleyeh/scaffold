package com.mok.scaffold.modules.sys.entity;

import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.entity.BaseEntity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.data.relational.core.mapping.Table;

/** 权限-菜单 */
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Menu.TABLE_NAME)
public class Menu extends BaseEntity {
    protected static final String TABLE_NAME = "sys_menu";

    private Long parentId = 0L;

    /** 类型： 1菜单，2按钮 */
    private Integer type = 0;

    @Length(max = 20, message = "菜单名称最大长度20字符")
    @NotBlank(message = "菜单名称不允许为空")
    private String name;

    /** 唯一 */
    private String routerName;

    private String routerPath;

    private String redirect;

    /** 图标 */
    private String icon;

    /**
     * 组件路径
     */
    private String component;

    /**
     * 权限标识
     */
    private String permission;

    /**
     * 链接地址
     */
    private String link;

    /** 是否缓存 */
    private Boolean cache;

    private Integer sort = 0;

    /** 禁用 启用 */
    private Boolean hide;

    /**
     * 是否固定
     */
    private Boolean isFixed;

    /**
     * 是否外部链接
     */
    private Boolean isExternalLinks;

    /**
     * 是否内嵌
     */
    private Boolean isEmbedded;

    public static String getTableName() {
        return TABLE_NAME;
    }
}
