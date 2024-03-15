package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.entity.BaseEntity;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;

import java.util.HashSet;
import java.util.Set;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = User.TABLE_NAME)
public class User extends BaseEntity {
    public static final String CACHE_NAME = "user";
    protected static final String TABLE_NAME = "sys_user";

    private Long deptId;

    @Length(max = 50, message = "用户名最长50字符")
    @NotEmpty(message = "用户名不允许为空")
    private String username;

    @NotEmpty(message = "密码不允许为空")
    private String password;

    @Length(max = 20, message = "昵称最长20字符")
    @NotEmpty(message = "昵称不允许为空")
    private String nickName;

    @Length(max = 11, message = "手机号最长11字符")
    @NotEmpty(message = "手机号不允许为空")
    private String phone;

    private String openId;

    private String headPortrait;

    /** 性别：0 女， 1男 */
    private Integer gender;

    /** 状态：0 禁用, 1正常 */
    private Integer state = 1;

    /**
     * 用户类型 0员工用户，1客户用户
     */
    private Integer userType;

    @Transient
    private Set<Role> roles = new HashSet<>();

    public static String getTableName() {
        return TABLE_NAME;
    }
}
