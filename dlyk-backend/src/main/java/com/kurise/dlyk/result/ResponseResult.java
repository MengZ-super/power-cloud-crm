package com.kurise.dlyk.result;

import com.kurise.dlyk.enums.CodeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Schema(description = "统一响应结果")
public class ResponseResult implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "响应状态码", example = "200", required = true)
    private int code;

    @Schema(description = "响应消息", example = "操作成功")
    private String msg;

    @Schema(description = "响应数据")
    private Object data;

    @Schema(description = "成功响应(无数据)")
    public static ResponseResult OK() {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .build();
    }

    @Schema(description = "自定义成功响应")
    public static ResponseResult OK(int code, String msg) {
        return ResponseResult.builder()
                .code(code)
                .msg(msg)
                .build();
    }

    @Schema(description = "成功响应(带数据)")
    public static ResponseResult OK(Object data) {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(CodeEnum.OK.getMsg())
                .data(data)
                .build();
    }

    @Schema(description = "枚举定义的成功响应")
    public static ResponseResult OK(CodeEnum codeEnum) {
        return ResponseResult.builder()
                .code(CodeEnum.OK.getCode())
                .msg(codeEnum.getMsg())
                .build();
    }

    @Schema(description = "失败响应(默认)")
    public static ResponseResult FAIL() {
        return ResponseResult.builder()
                .code(CodeEnum.FAIL.getCode())
                .msg(CodeEnum.FAIL.getMsg())
                .build();
    }

    @Schema(description = "自定义失败响应")
    public static ResponseResult FAIL(String msg) {
        return ResponseResult.builder()
                .code(CodeEnum.FAIL.getCode())
                .msg(msg)
                .build();
    }

    @Schema(description = "枚举定义的失败响应")
    public static ResponseResult FAIL(CodeEnum codeEnum) {
        return ResponseResult.builder()
                .code(codeEnum.getCode())
                .msg(codeEnum.getMsg())
                .build();
    }
}