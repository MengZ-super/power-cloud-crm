package com.kurise.dlyk.config.handler;

import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.RedisService;
import com.kurise.dlyk.utils.JSONUtils;
import com.kurise.dlyk.utils.ResponseUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 登录成功处理器
 */
@Component
public class MyLogoutSuccessHandler implements LogoutSuccessHandler {

    @Autowired
    private RedisService redisService;

    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        TUser user = (TUser) authentication.getPrincipal();
        if (user == null){
            ResponseResult result = ResponseResult.OK(CodeEnum.FAIL);
            ResponseUtils.write(response, JSONUtils.toJSON(result));
        }
        redisService.removeValue(Constants.REDIS_JWT_KEY + user.getId());
        ResponseResult result = ResponseResult.OK(CodeEnum.USER_LOGOUT);
        ResponseUtils.write(response, JSONUtils.toJSON(result));
    }
}
