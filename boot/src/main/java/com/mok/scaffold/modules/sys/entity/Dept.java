package com.mok.scaffold.modules.sys.entity;

import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.entity.BaseEntity;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Dept.TABLE_NAME)
public class Dept extends BaseEntity {

    public static final String CACHE_NAME = "dept";
    protected final static String TABLE_NAME = "sys_dept";

    private Long parentId = 0L;

    @Length(max = 50, message = "部门名称最长50字符")
    @NotEmpty(message = "部门名称不允许为空")
    private String name;

    private Integer sort = 0;

    /** 状态：0 禁用, 1正常 */
    private Boolean state;

    public static String getTableName() {
        return TABLE_NAME;
    }
}
