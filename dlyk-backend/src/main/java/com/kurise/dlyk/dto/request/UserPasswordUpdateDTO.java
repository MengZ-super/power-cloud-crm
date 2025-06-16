package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "用户密码修改DTO")
public class UserPasswordUpdateDTO implements Serializable {
    @Schema(description = "旧密码", example = "123456", required = true)
    private String oldPassword;

    @Schema(description = "新密码", example = "654321", required = true)
    private String newPassword;

    @Schema(description = "确认密码", example = "654321", required = true)
    private String confirmPassword;

    private static final long serialVersionUID = 1L;
}