package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "用户新增/更新DTO")
public class UserAddOrUpdateDTO {
    @Schema(description = "用户ID（新增时不传，更新时必传）", example = "1")
    private Integer id;

    @Schema(description = "姓名", example = "张三", required = true)
    private String name;

    @Schema(description = "登录账号", example = "zhangsan", required = true)
    private String loginAct;

    @Schema(description = "登录密码（新增时必传，更新时选填）", example = "123456")
    private String loginPwd;

    @Schema(description = "手机号", example = "13800138000", required = true)
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "账号是否过期（1不过期，0过期）", example = "1")
    private Integer accountNoExpired;

    @Schema(description = "密码是否过期（1不过期，0过期）", example = "1")
    private Integer credentialsNoExpired;

    @Schema(description = "账号是否锁定（1不锁定，0锁定）", example = "1")
    private Integer accountNoLocked;

    @Schema(description = "账号是否启用（1启用，0禁用）", example = "1")
    private Integer accountEnabled;
}