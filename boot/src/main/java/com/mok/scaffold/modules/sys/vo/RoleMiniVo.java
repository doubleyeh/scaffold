package com.mok.scaffold.modules.sys.vo;

import java.io.Serializable;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RoleMiniVo implements Serializable {
    private Long id;

    private String code;

    private String roleName;
}
