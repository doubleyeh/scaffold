package com.mok.scaffold.modules.sys.dto;

import lombok.*;

import java.io.Serializable;

@EqualsAndHashCode(callSuper = false)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleQueryDto implements Serializable {

    private String code;

    private String roleName;

    /** 状态：0 禁用, 1正常 */
    private Integer state;
}
