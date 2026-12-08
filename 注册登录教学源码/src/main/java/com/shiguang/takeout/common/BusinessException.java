package com.shiguang.takeout.common;

import lombok.Getter;

/**
 * 业务异常：携带响应码，交给 GlobalExceptionHandler 统一转成 Result
 *
 * new BusinessException("请输入账号")                              -> 400
 * new BusinessException(ResultCode.PASSWORD_ERROR, "账号或密码错误") -> 4001
 */
@Getter
public class BusinessException extends RuntimeException {

    private final Integer code;

    public BusinessException(String message) {
        this(ResultCode.BAD_REQUEST, message);
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ResultCode resultCode, String message) {
        this(resultCode.getCode(), message);
    }
}
