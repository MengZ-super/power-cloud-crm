package com.kurise.dlyk.utils;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ResponseUtils {

    /**
     * 向客户端（浏览器）返回 JSON 数据
     *
     * @param response HttpServletResponse 对象
     * @param result   要返回的 JSON 字符串（如 "{\"name\":\"张三\"}"）
     */
    public static void write(HttpServletResponse response, String result) {
        // 1. 设置响应头，告诉浏览器返回的是 JSON 格式，并使用 UTF-8 编码
        response.setContentType("application/json;charset=UTF-8");
        // 先声明，方便 finally 关闭
        PrintWriter writer = null;
        try {
            // 2. 获取 PrintWriter，用于向浏览器写数据
            writer = response.getWriter();

            // 3. 写入 JSON 数据
            writer.write(result);

            // 4. 强制刷新缓冲区，确保数据立即发送
            writer.flush();
        } catch (IOException e) {
            // 5. 如果发生 IO 异常（如网络中断），抛出 RuntimeException
            throw new RuntimeException(e);
        } finally {
            // 6. 确保关闭 PrintWriter，防止资源泄漏
            if (writer != null) {
                writer.close();
            }
        }
    }
}