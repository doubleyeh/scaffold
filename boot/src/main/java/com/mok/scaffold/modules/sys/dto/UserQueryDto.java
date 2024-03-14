package com.mok.scaffold.modules.sys.dto;

import lombok.*;

import java.io.Serializable;

@EqualsAndHashCode(callSuper = false)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserQueryDto implements Serializable {

    private Long deptId;

    private String userName;

    private String nickName;

    private String phone;

    /** 状态：0 禁用, 1正常 */
    private Integer state;

    /**
     * 用户类型 0员工用户，1客户用户
     */
    private Integer userType;
}
