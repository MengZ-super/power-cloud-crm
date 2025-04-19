package com.kurise.dlyk.config.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.service.RedisService;
import com.kurise.dlyk.utils.JSONUtils;
import com.kurise.dlyk.utils.JWTUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 用户登录成功后的处理
 */
@Component
public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    @Autowired
    private ObjectMapper objectMapper;
    @Resource
    private RedisService redisService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        // 登录成功，执行该方法，在该方法中返回json给前端，就行了
        // 从Spring Security获取用户信息
        TUser user = (TUser) authentication.getPrincipal();

        String userJSON = JSONUtils.toJSON(user);
        // 将完整的用户信息封装成 token
        String token = JWTUtils.createJWT(userJSON);

        String rememberMe = request.getParameter("rememberMe");

        redisService.setValue(Constants.REDIS_JWT_KEY + user.getId(), token);
        try {
            if (Boolean.parseBoolean(rememberMe)) {
                redisService.expire(Constants.REDIS_JWT_KEY + user.getId(), Constants.EXPIRE_TIME, TimeUnit.DAYS);
            } else {
                redisService.expire(Constants.REDIS_JWT_KEY + user.getId(), Constants.DEFAULT_EXPIRE_TIME, TimeUnit.MINUTES);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 创建响应Map
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("code", 200);
        responseMap.put("msg", "登录成功");
        responseMap.put("data", token);
        // 一次性序列化
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(responseMap));
    }
}
