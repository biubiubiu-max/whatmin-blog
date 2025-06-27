package com.whatmin.front.common.config;

import com.whatmin.tools.commons.handler.ServerUncaughtExceptionHandler;
import com.whatmin.tools.commons.thread.OwnerThreadFactory;
import com.whatmin.tools.transaction.annotation.SecureInvokeConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;


@Configuration
@EnableAsync
public class ThreadPoolConfig implements AsyncConfigurer, SecureInvokeConfigurer {
    /**
     * 项目共用线程池
     */
    public static final String MALLCHAT_EXECUTOR = "blog-Executor";
    private static final int CORE_POOL_SIZE = 2;
    private static final ThreadFactory threadFactory = (Runnable r) -> {
        Thread t = new Thread(r);
        Thread.setDefaultUncaughtExceptionHandler(new ServerUncaughtExceptionHandler());
        return t;
    };

    @Override
    public Executor getAsyncExecutor() {
        return blogExecutor();
    }

    @Override
    public Executor getSecureInvokeExecutor() {
        return blogExecutor();
    }

    @Bean(MALLCHAT_EXECUTOR)
    @Primary
    public ThreadPoolTaskExecutor blogExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(CORE_POOL_SIZE);
        executor.setMaxPoolSize(CORE_POOL_SIZE * 2);
        // 优雅停机
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setQueueCapacity(50);
        executor.setThreadNamePrefix("superchat-executor-");
        // 满了之后请求线程直接运行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 线程异常捕捉
        executor.setThreadFactory(new OwnerThreadFactory(executor));
        executor.setThreadFactory(threadFactory);
        executor.initialize();
        return executor;
    }
}
