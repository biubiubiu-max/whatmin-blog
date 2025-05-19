package com.whatmin.front.common.constant;

public class SystemConstant {
    private static final String BASE_KEY = "Sys:";

    public static final Integer PROTECT = 5;

    public static final String USER_CODE_WITH_CLIENT_KEY = "User-Code";

    /**
     * %s - 字符串类型（String）。将会被相应的字符串参数替换。
     * %d - 十进制整数（Integer, Long等）。用于任何整数值。
     * %f - 浮点数（Float, Double等）。默认情况下会输出6位小数，但你可以通过在其后添加一位整数来指定小数位数，例如%6.2f会输出至少6个字符宽，其中小数点后有两位的浮点数。
     * %c - 字符（Character）。用来输出单个字符。
     * %b - 布尔值（Boolean）。true或false会被替换为true或false字符串。
     * %x 或 %X - 十六进制整数。%x产生小写字母形式的a-f，%X产生大写字母形式的A-F。
     * %t - 时间/日期。后面可以跟不同的字母来指定时间或日期格式，例如 %ta 表示星期几的简写，%tY 表示四位年份等。
     * %tH: 小时（0-23）
     * %tM: 分钟（0-59）
     * %tS: 秒（0-59）
     */
    // 记录浏览器指纹标识 失败次数过多 具体拦截规则还没想好
    public static final String CLIENT_FILE_REDIS_KEY = "client:sign_%s";

    public static String getKey(String key, Object... objects) {
        return BASE_KEY + String.format(key, objects);
    }
}
