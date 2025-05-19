package com.whatmin.tools.commons.common;

import com.whatmin.tools.commons.enums.StatusCodeEnum;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 响应信息主体
 */
@Data
@Builder
public class R<T> implements Serializable {
    /**
     * 成功
     */
    public static final StatusCodeEnum SUCCESS = StatusCodeEnum.SUCCESS;
    /**
     * 失败
     */
    public static final StatusCodeEnum FAIL = StatusCodeEnum.FAIL;
    @Serial
    private static final long serialVersionUID = 1L;
    private int code;

    private String msg;

    private T data;

    private Boolean flag;

    public static <T> R<T> ok(T data) {
        return restResult(data, SUCCESS.getCode(), SUCCESS.getMsg(), true);
    }

    public static <Object> R<Object> ok() {
        return restResult(null, SUCCESS.getCode(), SUCCESS.getMsg(), true);
    }

    public static <T> R<T> ok(T data, String msg) {
        return restResult(data, SUCCESS.getCode(), msg, true);
    }

    public static <T> R<T> fail(int code, String msg) {
        return restResult(null, code, msg, false);
    }

    public static <T> R<T> fail(String msg) {
        return restResult(null, StatusCodeEnum.FAIL.getCode(), msg, false);
    }

    public static <T> R<T> error(String msg) {
        return restResult(null, StatusCodeEnum.FAIL.getCode(), msg, false);
    }

    public static <T> R<T> error(int code, String msg) {
        return restResult(null, code, msg, false);
    }

    private static <T> R<T> restResult(T data, int code, String msg, Boolean flag) {
        return R.<T>builder().code(code).msg(msg).flag(flag).data(data).build();
    }

    public static <T> Boolean isError(R<T> ret) {
        return !isSuccess(ret);
    }

    public static <T> Boolean isSuccess(R<T> ret) {
        return R.SUCCESS.getCode() == ret.getCode();
    }


    public static <T> R<T> httpError(StatusCodeEnum statusCodeEnum) {
        return restResult(null, statusCodeEnum.getCode(), statusCodeEnum.getMsg(), false);
    }

    public static <T> R<T> httpError(StatusCodeEnum statusCodeEnum, String msg) {
        return restResult(null, statusCodeEnum.getCode(), msg, false);
    }
}
