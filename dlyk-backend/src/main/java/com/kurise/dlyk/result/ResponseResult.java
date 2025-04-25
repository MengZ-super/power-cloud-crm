package com.kurise.dlyk.result;

import com.kurise.dlyk.enums.CodeEnum;
import lombok.*;

import java.io.Serializable;

/**
 * 统一封装web层向前端页面返回的结果
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseResult implements Serializable {
    private static final long serialVersionUID = 1L;

    // 表示返回的结果码，比如200成功，500失败
    private int code;

    // 表示返回的结果信息，比如 用户登录状态失效了，请求参数格式有误.......
    private String msg;

    // 表示返回的结果数据，数据可能是一个对象，也可以是一个List集合.....
    private Object data;

    public static ResponseResult OK() {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .build();
    }

    public static ResponseResult OK(int code, String msg) {
        return ResponseResult.builder()
                .code(code)
                .msg(msg)
                .build();
    }

    public static ResponseResult OK(Object data) {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .data(data)
                .build();
    }

    public static ResponseResult OK(CodeEnum codeEnum) {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(codeEnum.getMsg())
                .build();
    }

    public static ResponseResult FAIL() {
        return ResponseResult.builder()
                .code(CodeEnum.FAIL.getCode())
                .msg(CodeEnum.FAIL.getMsg())
                .build();
    }

    public static ResponseResult FAIL(String msg) {
        return ResponseResult.builder()
                .code(CodeEnum.FAIL.getCode())
                .msg(msg)
                .build();
    }

    public static ResponseResult FAIL(CodeEnum codeEnum) {
        return ResponseResult.builder()
                .code(codeEnum.getCode())
                .msg(codeEnum.getMsg())
                .build();
    }
}

