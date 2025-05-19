package com.whatmin.front.common.config;

import com.whatmin.front.common.interceptor.TokenInterceptor;
import com.whatmin.front.common.interceptor.UserCodeInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final UserCodeInterceptor userCodeInterceptor;
    private final TokenInterceptor tokenInterceptor;

    @Autowired
    public WebMvcConfig(UserCodeInterceptor userCodeInterceptor, TokenInterceptor tokenInterceptor) {
        this.userCodeInterceptor = userCodeInterceptor;
        this.tokenInterceptor = tokenInterceptor;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 跨域相关配置, 并让 authorization 可在响应头中出现
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("POST", "GET")
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(userCodeInterceptor);
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/capi/**");
    }
}
