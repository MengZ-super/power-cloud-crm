package com.kurise.dlyk.config.handler;

import com.kurise.dlyk.result.ResponseResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kurise.dlyk.utils.JSONUtils;
import com.kurise.dlyk.utils.ResponseUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 登录失败的处理器
 */
@Component
public class MyAuthenticationFailureHandler implements AuthenticationFailureHandler {
    // 使用Spring注入的ObjectMapper（推荐）
    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        // 登录失败，执行该方法，在该方法中返回json给前端，就行了
        // 登录失败的统一结果
        ResponseResult result = ResponseResult.FAIL(exception.getMessage());

        //把R对象转成json
        String resultJSON = JSONUtils.toJSON(result);

        //把R以json返回给前端
        ResponseUtils.write(response, resultJSON);
    }
}
