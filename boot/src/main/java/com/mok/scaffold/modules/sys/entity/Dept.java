package com.mok.scaffold.modules.sys.entity;

import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import com.mok.scaffold.common.constant.Sys;
import com.mok.scaffold.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Dept.TABLE_NAME)
@Where(clause = Sys.JPA_WHERE_CLAUSE)
@Entity
public class Dept extends BaseEntity {

    public static final String CACHE_NAME = "dept";
    protected final static String TABLE_NAME = "sys_dept";

    @Column(nullable = false)
    private Long parentId = 0L;

    @Column(length = 64)
    @Length(max = 50, message = "部门名称最长50字符")
    @NotEmpty(message = "部门名称不允许为空")
    private String name;

    @Column(length = 4)
    private Integer sort = 0;

    /** 状态：0 禁用, 1正常 */
    @Column(length = 1, nullable = false)
    private Boolean state;
}
