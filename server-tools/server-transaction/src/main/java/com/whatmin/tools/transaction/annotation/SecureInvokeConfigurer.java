package com.whatmin.tools.transaction.annotation;

import org.springframework.lang.Nullable;

import java.util.concurrent.Executor;


public interface SecureInvokeConfigurer {
    @Nullable
    default Executor getSecureInvokeExecutor() {
        return null;
    }

}
