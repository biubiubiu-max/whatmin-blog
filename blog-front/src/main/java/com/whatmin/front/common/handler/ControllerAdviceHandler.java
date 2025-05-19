package com.whatmin.front.common.handler;

import cn.dev33.satoken.exception.NotLoginException;
import com.whatmin.tools.commons.common.R;
import com.whatmin.tools.commons.enums.StatusCodeEnum;
import com.whatmin.tools.commons.exception.ClientException;
import com.whatmin.tools.commons.exception.OutException;
import com.whatmin.tools.commons.exception.ServerException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class ControllerAdviceHandler {

    @ExceptionHandler(value = ServerException.class)
    public R<?> errorHandler(ServerException e) {
        return R.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(value = ClientException.class)
    public R<?> errorHandler(ClientException e) {
        return R.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(value = OutException.class)
    public R<?> errorHandler(OutException e) {
        return R.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public R<?> errorHandler(MethodArgumentNotValidException e) {
        log.error("客户端入参校验异常: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_CLIENT.getCode(), Objects.requireNonNull(e.getBindingResult().getFieldError()).getDefaultMessage());
    }

    @ExceptionHandler(NotLoginException.class)
    public R<?> errorHandler(NotLoginException e) {
        log.error("无法访问: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_FREEZE_LOGIN.getCode(), StatusCodeEnum.FAIL_FREEZE_LOGIN.getMsg());
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public R<?> errorHandler(HttpRequestMethodNotSupportedException e) {
        log.error("服务处理异常: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_SYS.getCode(), "服务处理异常!");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R<?> errorHandler(HttpMessageNotReadableException e) {
        log.error("调用异常: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_NOT_FOUND.getCode(), StatusCodeEnum.FAIL_NOT_FOUND.getMsg());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public R<?> errorHandler(NoResourceFoundException e) {
        log.error("无效接口调用: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_NOT_DATA.getCode(), StatusCodeEnum.FAIL_NOT_DATA.getMsg());
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public R<?> errorHandler(HandlerMethodValidationException e) {
        log.error("FAIL_VALIDATION: {}", e.getMessage());
        return R.fail(StatusCodeEnum.FAIL_VALIDATION.getCode(), StatusCodeEnum.FAIL_VALIDATION.getMsg());
    }

    @ExceptionHandler(value = Exception.class)
    public R<?> errorHandler(Exception e) {
        // e.printStackTrace();
        // 输出日志
        log.error("未知的系统异常", e);
        log.error("错误代码: {}", StatusCodeEnum.FAIL_SYS_UNKNOWN.getCode());
        return R.fail(StatusCodeEnum.FAIL_SYS_UNKNOWN.getCode(), StatusCodeEnum.FAIL_SYS_UNKNOWN.getMsg());
    }


    @ExceptionHandler(value = MissingServletRequestParameterException.class)
    public R<?> errorHandler(MissingServletRequestParameterException e) {
        // e.printStackTrace();
        // 输出日志
        log.error("未知的系统异常", e);
        log.error("错误代码: {}", StatusCodeEnum.FAIL_MISSING_PARAMETER.getCode());
        return R.fail(StatusCodeEnum.FAIL_MISSING_PARAMETER.getCode(), StatusCodeEnum.FAIL_MISSING_PARAMETER.getMsg());
    }



    @ExceptionHandler(value = BadSqlGrammarException.class)
    public R<?> errorHandler(BadSqlGrammarException e) {
        // e.printStackTrace();
        // 输出日志
        log.error("sql有问题", e);
        log.error("错误代码: {}", StatusCodeEnum.FAIL_SYS_SQL_ERROR.getCode());
        return R.fail(StatusCodeEnum.FAIL_SYS_SQL_ERROR.getCode(), StatusCodeEnum.FAIL_SYS_SQL_ERROR.getMsg());
    }
}