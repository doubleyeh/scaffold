package com.mok.scaffold.modules.sys.vo;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode
@ToString
@Data
public class UserInfoVo implements Serializable {

    private String userName;

    private String nickName;

    private String phone;

    /** 性别：0 女， 1男 */
    private Integer gender;

    private String headPortrait;

    private LocalDateTime loginTime;
}
