package com.whatmin.tools.commons.utils;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.lionsoul.ip2region.xdb.Searcher;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.FileCopyUtils;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;

import static com.whatmin.tools.commons.constant.ipDBConstants.DB_PATH;
import static com.whatmin.tools.commons.constant.ipDBConstants.LOCAL_IP;


@Slf4j
public class IpUtil {
    private static final String[] HEADERS_TO_CHECK = {"x-forwarded-for", "Proxy-Client-IP", "WL-Proxy-Client-IP", "X-Real-IP"};
    private static final int IP_MAX_LENGTH = 15;
    private static final String UNKNOWN = "unknown";

    /**
     * 从HttpServletRequest中获取客户端IP地址
     * 处理多级代理情况，返回有效客户端IP
     *
     * @params: request HTTP请求对象
     * @return: 处理后的客户端IP地址
     * @author: 开发者名称
     */
    public static String getIpAddr(HttpServletRequest request) {
        try {
            String ipAddress = getClientIpFromHeaders(request);

            if (isLocalOrEmpty(ipAddress)) {
                ipAddress = getServerLocalIp();
            }

            return processMultiIp(ipAddress);
        } catch (Exception e) {
            log.error("获取请求IP地址失败", e);
            return "";
        }
    }

    /**
     * 从请求头中遍历获取客户端IP
     *
     * @params: request HTTP请求对象
     * @return: 首个有效的请求头IP地址
     */
    private static String getClientIpFromHeaders(HttpServletRequest request) {
        for (String header : HEADERS_TO_CHECK) {
            String ip = request.getHeader(header);
            if (isValidIp(ip)) return ip;
        }
        return request.getRemoteAddr();
    }

    /**
     * 校验IP有效性
     *
     * @params: ip 待校验的IP地址
     * @return: 是否有效
     */
    private static boolean isValidIp(String ip) {
        return StringUtils.isNotBlank(ip) && !UNKNOWN.equalsIgnoreCase(ip);
    }

    /**
     * 判断是否为本地或空IP
     *
     * @params: ip 待判断的IP地址
     * @return: 是否本地/空IP
     */
    private static boolean isLocalOrEmpty(String ip) {
        return StringUtils.isBlank(ip) || LOCAL_IP.equals(ip);
    }

    /**
     * 获取服务器本地IP地址
     *
     * @return: 本机IP地址
     */
    private static String getServerLocalIp() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            log.error("获取本机IP地址失败", e);
            return "";
        }
    }

    /**
     * 处理多IP情况（如代理链）
     *
     * @params: ipAddress 原始IP地址字符串
     * @return: 处理后的单个IP地址
     */
    private static String processMultiIp(String ipAddress) {
        if (StringUtils.isNotBlank(ipAddress) && ipAddress.length() > IP_MAX_LENGTH) {
            int commaIndex = ipAddress.indexOf(",");
            return commaIndex > 0 ? ipAddress.substring(0, commaIndex) : ipAddress;
        }
        return ipAddress;
    }

    /**
     * 根据IP地址获取地理位置信息
     *
     * @params: ip 需要查询的IP地址
     * @return: IP对应的地理位置信息
     * @throws: IOException 数据库读取异常
     */
    public static String getAddr(String ip) throws IOException {
        try (InputStream inputStream = new ClassPathResource(DB_PATH).getInputStream()) {
            byte[] cBuff = FileCopyUtils.copyToByteArray(inputStream);
            return searchIp(ip, cBuff);
        } catch (Exception e) {
            log.error("加载IP数据库失败，路径：{}", DB_PATH, e);
            return null;
        }
    }

    /**
     * 使用IP2Region数据库查询IP地理位置
     *
     * @params: ip 需要查询的IP地址
     * @params: cBuff 数据库字节缓存
     * @return: 格式化后的地理位置信息
     * @author: 开发者名称
     */
    private static String searchIp(String ip, byte[] cBuff) {
        if (!isValidIpFormat(ip)) {
            log.warn("IP格式校验不通过: {}", ip);
            return "";
        }

        if (cBuff == null) {
            log.error("IP数据库缓存为空");
            return "";
        }

        Searcher searcher = null;
        try {
            searcher = Searcher.newWithBuffer(cBuff);
            String result = searcher.search(ip);
            return StringUtils.defaultIfEmpty(result, "");
        } catch (IOException e) {
            log.error("IP地址查询失败[{}]: {}", ip, e.getMessage());
            return "";
        } catch (Exception e) {
            log.error("IP查询系统异常[{}]", ip, e);
            throw new RuntimeException("IP查询系统异常", e);
        } finally {
            if (searcher != null) {
                try {
                    searcher.close();
                } catch (IOException e) {
                    log.error("Searcher资源关闭失败", e);
                }
            }
        }
    }

    /**
     * 校验IP地址格式有效性
     *
     * @params: ip 待校验的IP地址
     * @return: 是否为合法IP格式
     * @author: 开发者名称
     */
    private static boolean isValidIpFormat(String ip) {
        if (StringUtils.isBlank(ip)) return false;
        String pattern = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
        return ip.matches(pattern);
    }

    /**
     * 判断是否为本地网络IP地址
     *
     * @params: ip 待检测的IP地址
     * @return: 是否属于私有地址段
     * @author: 开发者名称
     */
    public static boolean isLocalIp(String ip) {
        if (StringUtils.isBlank(ip)) {
            log.warn("检测本地IP时接收到空值");
            return false;
        }

        try {
            InetAddress inetAddress = InetAddress.getByName(ip);
            byte[] bytes = inetAddress.getAddress();
            return isPrivateIPv4(bytes);
        } catch (UnknownHostException e) {
            log.error("IP地址解析失败[{}]", ip, e);
            return false;
        }
    }

    /**
     * 判断IPv4地址是否属于私有地址段
     *
     * @params: bytes IPv4地址字节数组
     * @return: 是否私有地址
     * @author: 开发者名称
     */
    private static boolean isPrivateIPv4(byte[] bytes) {
        if (bytes.length != 4) {
            log.warn("非IPv4地址字节数组");
            return false;
        }

        int firstByte = bytes[0] & 0xFF;
        int secondByte = bytes[1] & 0xFF;

        return (firstByte == 10) ||               // 10.0.0.0/8 私有地址段
                (firstByte == 172 && secondByte >= 16 && secondByte <= 31) ||  // 172.16.0.0/12 私有地址段
                (firstByte == 192 && secondByte == 168);                       // 192.168.0.0/16 私有地址段
    }
}
