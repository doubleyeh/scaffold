package com.mok.scaffold.modules.sys.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class EditPwdDto implements Serializable {

    @NotEmpty(message = "旧密码不允许为空")
    private String oldPassword;

    @NotEmpty(message = "新密码不允许为空")
    private String newPassword;
}
