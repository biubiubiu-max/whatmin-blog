package com.whatmin.tools.commons.handler;

import com.whatmin.tools.commons.exception.ServerException;
import lombok.extern.slf4j.Slf4j;


@Slf4j
public class ServerUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final ServerUncaughtExceptionHandler INSTANCE = new ServerUncaughtExceptionHandler();

    public static ServerUncaughtExceptionHandler getInstance() {
        return INSTANCE;
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        log.error("Exception in thread {} ", t.getName(), e);
        // 补全方法，抛出异常，输出日志
        throw new ServerException(e.getMessage());
    }

}
