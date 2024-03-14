package com.mok.scaffold.modules.sys.entity;

import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.entity.BaseEntity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;

@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Role.TABLE_NAME)
public class Role extends BaseEntity {
    protected static final String TABLE_NAME = "sys_role";

    @Length(max = 50, message = "角色名称最长50字符")
    @NotBlank(message = "角色名称不允许为空")
    private String roleName;

    @Length(max = 50, message = "角色编码最长50字符")
    @NotBlank(message = "角色编码不允许为空")
    private String code;

    /** 禁用 启用 */
    private Boolean state;

    @Transient
    private List<Menu> authorities;

    public static String getTableName() {
        return TABLE_NAME;
    }
}
