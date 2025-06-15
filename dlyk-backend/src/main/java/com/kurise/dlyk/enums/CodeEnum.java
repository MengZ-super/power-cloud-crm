package com.kurise.dlyk.enums;

import lombok.*;

@Getter
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
public enum CodeEnum {

    OK(200, "成功"),

    FAIL(500, "失败"),

    TOKEN_IS_EMPTY(901, "请求Token参数为空"),

    TOKEN_IS_ERROR(902, "请求Token有误"),

    TOKEN_IS_EXPIRED(903, "请求Token已过期"),

    TOKEN_IS_NONE_MATCH(904, "请求Token不匹配"),

    PAGE_IS_EMPTY(1001, "分页参数为空"),

    PARAMS_IS_EMPTY(1002, "参数为空"),

    USER_LOGOUT(200, "注销登录"),

    ACCOUNT_IS_ENABLE_NOT_DELETE(1003, "账号已启用，不能删除"),
    DATA_ACCESS_EXCEPTION(500, "数据库操作失败"),

    ACCESS_DENIED(500, "权限不足"),


    PHONE_EXIST(500, "手机号已经存在"),

    DATA_NOT_EXIST(500, "数据不存在"),

    N_C_PASSWORD_IS_NOT_SAME(500, "新密码与确认密码不一致，请检查"),

    OLD_PASSWORD_IS_ERROR(500, "原密码错误，请重新输入"),

    NEW_PASSWORD_SAME_AS_OLD(500, "新旧密码一致，请重新输入");

    // 结果码
    private int code;

    // 结果信息
    @NonNull
    private String msg;

}
