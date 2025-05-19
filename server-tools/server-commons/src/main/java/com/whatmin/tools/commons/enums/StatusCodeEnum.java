package com.whatmin.tools.commons.enums;

import lombok.Getter;

/**
 * 状态码枚举
 *
 * @author jf.sun
 */
@Getter
public enum StatusCodeEnum {
    /**
     * 操作成功
     */
    SUCCESS(10000, "成功!"),

    /**
     * 客户端错误异常
     */
    FAIL_CLIENT(11001, ""),
    FAIL_OUT(12001, ""),

    FAIL_NOT_AUTH(14041, "权限不足！"),
    FAIL_MISSING_PARAMETER(14042, "参数丢失！"),

    FAIL_FREEZE_LOGIN(14041, "访问失败！"),

    // 没找到对应的接口、方法
    FAIL_NOT_DATA(14050, "请求错误！"),

    FAIL_NOT_FOUND(14060, "服务拒绝请求！"),
    FAIL_VALIDATION(14070, "执行异常！"),

    /**
     * 操作失败
     */
    FAIL(20100, "失败"),

    FAIL_WEAK(20500, "未知异常！"),

    /**
     * 服务器异常
     */
    FAIL_SYS(50001, "服务器异常！"),
    FAIL_SYS_SQL_ERROR(50003, "系统异常！"),

    FAIL_SYS_UNKNOWN(50002, "UNKNOWN！");

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 返回信息
     */
    private final String msg;

    // 枚举实例直接在定义时通过 (code, msg) 初始化，无需额外的构造方法。
    StatusCodeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
