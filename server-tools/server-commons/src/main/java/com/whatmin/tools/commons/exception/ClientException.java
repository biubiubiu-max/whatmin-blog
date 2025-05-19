package com.whatmin.tools.commons.exception;


import com.whatmin.tools.commons.enums.StatusCodeEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class ClientException extends RuntimeException{

    private final String message;
    private Integer code = StatusCodeEnum.FAIL_CLIENT.getCode();

    public ClientException(String message) {
        this.message = message;
    }
}
