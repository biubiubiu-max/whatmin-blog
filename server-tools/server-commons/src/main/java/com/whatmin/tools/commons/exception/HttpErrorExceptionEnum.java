package com.whatmin.tools.commons.exception;

import cn.hutool.json.JSONUtil;
import com.whatmin.tools.commons.common.R;
import com.whatmin.tools.commons.enums.StatusCodeEnum;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

import java.io.IOException;

@AllArgsConstructor
public enum HttpErrorExceptionEnum {
    BAD_REQUEST(400, "请求参数错误"),
    ACCESS_DENIED(401, "登录失效，请重新登录"),
    UNAUTHORIZED(403, "登录失效，请重新登录"),
    NOT_FOUND(404, "请求资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不允许"),
    NOT_ACCEPTABLE(406, "请求资源不可接受"),
    REQUEST_TIMEOUT(408, "请求超时"),
    CONFLICT(409, "请求冲突"),
    GONE(410, "请求资源已过期"),
    UNSUPPORTED_MEDIA_TYPE(415, "请求资源类型不支持"),
    ;

    private final Integer httpCode;
    private final String msg;

    public Integer getErrorCode() {
        return this.httpCode;
    }

    public Integer getErrorMsg() {
        return this.httpCode;
    }

    public void sendError(HttpServletResponse response, StatusCodeEnum statusCodeEnum) throws IOException {
        response.setStatus(this.getErrorCode());
        R<Object> responseData = R.httpError(statusCodeEnum);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(JSONUtil.toJsonStr(responseData));
    }

    public void sendError(HttpServletResponse response, StatusCodeEnum statusCodeEnum, String msg) throws IOException {
        response.setStatus(this.getErrorCode());
        R<Object> responseData = R.httpError(statusCodeEnum, msg);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(JSONUtil.toJsonStr(responseData));
    }
}
