package com.mok.scaffold.modules.sys.vo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

import com.mok.scaffold.modules.sys.entity.Dept;
import com.mok.scaffold.modules.sys.entity.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserVo implements Serializable {

    private Long id;

    private Dept dept;

    private String userName;

    private String nickName;

    private String phone;

    private String openId;

    /** 性别：0 女， 1男 */
    private Integer gender;

    /** 状态：0 禁用, 1正常 */
    private Integer state;

    private Set<Role> roles;

    /**
     * 推荐人ID
     */
    private Long referrerId;

    private Integer userType;

    private String referrerName;

    private LocalDateTime createdTime;

    private String headPortrait;
}
