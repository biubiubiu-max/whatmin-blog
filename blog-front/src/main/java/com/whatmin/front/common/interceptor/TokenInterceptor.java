package com.whatmin.front.common.interceptor;

import cn.dev33.satoken.stp.StpUtil;
import com.whatmin.tools.commons.enums.StatusCodeEnum;
import com.whatmin.tools.commons.exception.HttpErrorExceptionEnum;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.Objects;


@Component
@Order(9)
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {
    public static final String ATTRIBUTE_UID = "uid";

    // public static final String AUTHORIZATION_HEADER = "Authorization";
    @Value("${sa-token.token-name}")
    public String AUTHORIZATION_HEADER;
    @Value("${sa-token.token-prefix}")
    public String AUTHORIZATION_SCHEMA;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        // 没有登陆
        boolean isPublicURI = isPublicURI(request.getRequestURI());
        if (isPublicURI) {
            return true;
        }

        String token = getToken();
        Object validUid = StpUtil.getLoginIdByToken(token);
        log.info("[satoken] login id: {}", validUid);
        // 有登录态 直接通过
        if (Objects.nonNull(validUid)) {
            request.setAttribute(ATTRIBUTE_UID, validUid);
            return true;
        }

        // 又没有登录态，又不是公开路径，返回401
        HttpErrorExceptionEnum.ACCESS_DENIED.sendError(response, StatusCodeEnum.FAIL_NOT_AUTH);
        return false;

    }

    private boolean isPublicURI(String requestURI) {
        String[] split = requestURI.split("/");
        return split.length > 2 && "public".equals(split[3]);
    }

    private String getToken() {
        return StpUtil.getTokenValue();
    }
}
