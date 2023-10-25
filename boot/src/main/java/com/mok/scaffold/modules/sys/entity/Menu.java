package com.mok.scaffold.modules.sys.entity;

import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

/** 权限-菜单 */
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Menu.TABLE_NAME)
@Where(clause = Sys.JPA_WHERE_CLAUSE)
@Entity
public class Menu extends BaseEntity {
    protected static final String TABLE_NAME = "sys_menu";

    @Column(nullable = false)
    private Long parentId = 0L;

    /** 类型： 1菜单，2按钮 */
    @Column(length = 2)
    private Integer type = 0;

    @Column(length = 20)
    @Length(max = 20, message = "菜单名称最大长度20字符")
    @NotBlank(message = "菜单名称不允许为空")
    private String name;

    /** 唯一 */
    @Column(nullable = false, length = 50)
    private String routerName;

    @Column(length = 50)
    private String routerPath;

    @Column(length = 50)
    private String redirect;

    /** 图标 */
    @Column(length = 200)
    private String icon;

    /**
     * 组件路径
     */
    @Column(length = 64)
    private String component;

    /**
     * 权限标识
     */
    @Column(length = 32)
    private String permission;

    /**
     * 链接地址
     */
    private String link;

    /** 是否缓存 */
    private Boolean cache;

    @Column(length = 4)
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
}
