package com.kurise.dlyk.dto.request;

import lombok.Data;

@Data
public class UserAddOrUpdateDTO {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 姓名
     */
    private String name;
    /**
     * 登录账号
     */
    private String loginAct;
    /**
     * 登录密码
     */
    private String loginPwd;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 账号是否过期
     */
    private Integer accountNoExpired;
    /**
     * 密码是否过期
     */
    private Integer credentialsNoExpired;
    /**
     * 账号是否锁定
     */
    private Integer accountNoLocked;
    /**
     * 账号是否启用
     */
    private Integer accountEnabled;
}
