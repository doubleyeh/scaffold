package com.mok.scaffold.modules.sys.entity;

import java.util.List;

import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Role.TABLE_NAME)
@Where(clause = Sys.JPA_WHERE_CLAUSE)
@Entity
public class Role extends BaseEntity {
    protected static final String TABLE_NAME = "sys_role";

    @Column(length = 50)
    @Length(max = 50, message = "角色名称最长50字符")
    @NotBlank(message = "角色名称不允许为空")
    private String roleName;

    @Column(length = 50)
    @Length(max = 50, message = "角色编码最长50字符")
    @NotBlank(message = "角色编码不允许为空")
    private String code;

    /** 禁用 启用 */
    private Boolean state;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "sys_role_menu", joinColumns = { @JoinColumn(name = "role_id") }, inverseJoinColumns = {
            @JoinColumn(name = "menu_id") })
    private List<Menu> authorities;
}
