package com.whatmin.front.common.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.whatmin.tools.commons.common.R;
import com.whatmin.tools.commons.enums.StatusCodeEnum;
import com.whatmin.tools.commons.exception.HttpErrorExceptionEnum;
import com.whatmin.tools.commons.utils.RedisUtils;
import com.whatmin.front.common.constant.SystemConstant;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;


@Order(10)
@Slf4j
@Component
public class UserCodeInterceptor implements HandlerInterceptor {

    @Autowired
    private ObjectMapper objectMapper; // 自动注入ObjectMapper实例用于转换对象到JSON字符串

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        String userCode = request.getHeader(SystemConstant.USER_CODE_WITH_CLIENT_KEY);

        // 检查User-Code是否为空
        if (userCode == null || userCode.isEmpty()) {
            HttpErrorExceptionEnum.BAD_REQUEST.sendError(response, StatusCodeEnum.FAIL_NOT_FOUND, "环境异常!");
            return false;
        }

        String eKey = SystemConstant.getKey(SystemConstant.CLIENT_FILE_REDIS_KEY, userCode);
        String errRes = RedisUtils.get(eKey);
        if (errRes != null && Long.parseLong(RedisUtils.get(eKey)) >= SystemConstant.PROTECT) {
            HttpErrorExceptionEnum.BAD_REQUEST.sendError(response, StatusCodeEnum.FAIL_NOT_FOUND, "拒绝进入系统！");
            return false;
        }

        // User-Code存在，继续处理请求
        return true;
    }

    private void genResErrMsg(HttpServletResponse response, String errorJson) throws IOException {
        // 如果没有User-Code，可以设置响应状态码并返回false阻止请求继续
        // 使用R这个class进行数据返回
        // 构建错误响应
        R<String> errorResponse = R.error(StatusCodeEnum.FAIL_NOT_FOUND.getCode(), errorJson);
        // 将错误响应转换为JSON字符串
        objectMapper.writeValueAsString(errorResponse);
        // 设置响应内容类型为application/json
        response.setContentType("application/json;charset=UTF-8");
        // 设置响应状态码，例如400表示客户端错误
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        // 写入错误响应到输出流
        response.getWriter().write(errorJson);
    }
}
