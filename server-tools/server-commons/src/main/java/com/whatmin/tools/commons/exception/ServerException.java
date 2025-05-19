package com.whatmin.tools.commons.exception;

import com.whatmin.tools.commons.enums.StatusCodeEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ServerException extends RuntimeException {

    private final String message;
    private Integer code = StatusCodeEnum.FAIL_WEAK.getCode();

    public ServerException(String message) {
        this.message = message;
    }

    public ServerException(StatusCodeEnum statusCodeEnum) {
        this.code = statusCodeEnum.getCode();
        this.message = statusCodeEnum.getMsg();
    }

}
