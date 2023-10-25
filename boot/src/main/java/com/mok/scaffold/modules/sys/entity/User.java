package com.mok.scaffold.modules.sys.entity;

import java.util.HashSet;
import java.util.Set;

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
import jakarta.persistence.ManyToOne;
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
@Table(name = User.TABLE_NAME)
@Where(clause = Sys.JPA_WHERE_CLAUSE)
@Entity
public class User extends BaseEntity {
    public static final String CACHE_NAME = "user";
    protected static final String TABLE_NAME = "sys_user";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dept_id")
    private Dept dept;

    @Column(length = 64, unique = true)
    @Length(max = 50, message = "用户名最长50字符")
    @NotEmpty(message = "用户名不允许为空")
    private String userName;

    @Column(length = 64)
    @NotEmpty(message = "密码不允许为空")
    private String password;

    @Column(length = 20)
    @Length(max = 20, message = "昵称最长20字符")
    @NotEmpty(message = "昵称不允许为空")
    private String nickName;

    @Column(length = 20)
    @Length(max = 11, message = "手机号最长11字符")
    @NotEmpty(message = "手机号不允许为空")
    private String phone;

    @Column(length = 64)
    private String openId;

    @Column(length = 200)
    private String headPortrait;

    /** 性别：0 女， 1男 */
    @Column(length = 1)
    private Integer gender;

    /** 状态：0 禁用, 1正常 */
    @Column(length = 1, nullable = false)
    private Integer state = 1;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "sys_user_role", joinColumns = {
            @JoinColumn(name = "user_id", referencedColumnName = "id") }, inverseJoinColumns = {
                    @JoinColumn(name = "role_id", referencedColumnName = "id") })
    private Set<Role> roles = new HashSet<>();

    /**
     * 推荐人ID
     */
    @Column()
    private Long referrerId;

    /**
     * 用户类型 0员工用户，1客户用户
     */
    @Column
    private Integer userType;
}
