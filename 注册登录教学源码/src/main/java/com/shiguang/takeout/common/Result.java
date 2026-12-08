package com.shiguang.takeout.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果
 *
 * code 统一取自 ResultCode：
 *   200   成功
 *   400   参数错误 / 校验失败
 *   4001  账号或密码错误
 *   401   未登录
 *   500   系统异常
 */
@Data
public class Result<T> implements Serializable {

    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success() {
        return success(ResultCode.SUCCESS.getMessage(), null);
    }

    public static <T> Result<T> success(T data) {
        return success(ResultCode.SUCCESS.getMessage(), data);
    }

    public static <T> Result<T> success(String msg, T data) {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = msg;
        r.data = data;
        return r;
    }

    public static <T> Result<T> error(String msg) {
        return error(ResultCode.BAD_REQUEST, msg);
    }

    public static <T> Result<T> error(ResultCode resultCode, String msg) {
        return error(resultCode.getCode(), msg);
    }

    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> r = new Result<>();
        r.code = code;
        r.msg = msg;
        return r;
    }
}
