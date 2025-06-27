package com.whatmin.tools.commons.thread;

import com.whatmin.tools.commons.exception.ServerException;
import com.whatmin.tools.commons.handler.ServerUncaughtExceptionHandler;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ThreadFactory;


@AllArgsConstructor
@Slf4j
public class OwnerThreadFactory implements ThreadFactory {
    static final String THREAD_NAME_PREFIX = "OwnerThread-";

    private final ThreadFactory factory;

    @Override
    public Thread newThread(@NonNull Runnable r) {
        Thread thread = factory.newThread(r);
        if (thread != null) {
            thread.setUncaughtExceptionHandler(ServerUncaughtExceptionHandler.getInstance());
            thread.setName(THREAD_NAME_PREFIX +thread.threadId());
        } else {
            throw new ServerException("线程创建失败, 我非常难过!!!");
        }
        return thread;
    }
}
