package com.shiguang.takeout.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一响应状态码
 *
 * 200   成功
 * 400   参数错误 / 校验失败（例如空用户名）
 * 4001  账号或密码错误
 * 401   未登录或登录已失效
 * 500   服务器内部错误
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "参数错误"),
    PASSWORD_ERROR(4001, "账号或密码错误"),
    ACCOUNT_DISABLED(4003, "账号已被禁用"),
    UNAUTHORIZED(401, "未登录或登录已失效"),
    ERROR(500, "服务器内部错误");

    private final Integer code;
    private final String message;
}
