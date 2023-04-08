package com.mok.scaffold.modules.sys.dto;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;

@Data
public class EditPwdDto implements Serializable {

    @NotEmpty(message = "旧密码不允许为空")
    private String oldPassword;

    @NotEmpty(message = "新密码不允许为空")
    private String newPassword;
}
