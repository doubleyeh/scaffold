package com.mok.scaffold.modules.sys.dto;

import lombok.*;

import java.io.Serializable;

@EqualsAndHashCode(callSuper = false)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeptQueryDto implements Serializable {

    private Long parentId;

    private String name;

    /** 状态：0 禁用, 1正常 */
    private Integer state;
}
