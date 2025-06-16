package com.kurise.dlyk.config;

import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.utils.JSONUtils;
import com.kurise.dlyk.utils.JWTUtils;
import com.kurise.dlyk.utils.RedisUtils;
import com.kurise.dlyk.utils.ResponseUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class TokenVerifyFilterConfig extends OncePerRequestFilter {

    @Resource
    private RedisUtils redisService;

    // spring boot框架的ioc容器中已经创建好了该线程池，可以注入直接使用
    @Resource
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String requestURI = request.getRequestURI();
        // 使用明确的路径检查
        if (requestURI.equals(Constants.LOGIN_URI) ||
                requestURI.equals("/doc.html") ||
                requestURI.equals("/favicon.ico") ||
                requestURI.startsWith("/webjars/") ||
                requestURI.startsWith("/swagger-ui/") ||
                requestURI.startsWith("/swagger-resources/") ||
                requestURI.equals("/v3/api-docs") ||
                requestURI.startsWith("/v3/api-docs/") ||
                requestURI.equals("/swagger-ui.html")) {
            filterChain.doFilter(request, response);
            return;
        }
        //
        // 2. 否则从请求头中拿到token；
        else {
            String token = null;
            log.info("请求路径：{}", request.getRequestURI());
            // 2.1 如果是Excel相关的从路径参数获取token; customer/exportExcel/Authorization=xxx
            if (request.getRequestURI().contains(Constants.EXPORT_EXCEL_URI)) {
                token = request.getParameter(Constants.TOKEN_NAME);
            }
            // 2.2 如果是其他请求 从请求头中获取；
            else {
                token = request.getHeader(Constants.TOKEN_NAME);
            }
            // 3. 拿到token后对token进行校验；
            if (!StringUtils.hasText(token)) {
                ResponseResult result = ResponseResult.FAIL(CodeEnum.TOKEN_IS_EMPTY);
                ResponseUtils.write(response, JSONUtils.toJSON(result));
            }
            // 3.1token是否被篡改过；
            if (!JWTUtils.verifyJWT(token)) {
                ResponseResult result = ResponseResult.FAIL(CodeEnum.TOKEN_IS_ERROR);
                ResponseUtils.write(response, JSONUtils.toJSON(result));
            }
            // 4. 解析token 获取user;
            TUser tUser = JWTUtils.parseUserFromJWT(token);
            // 5. 从redis中拿到user.id对应的token；
            String redisToken = redisService.get(Constants.REDIS_JWT_KEY + tUser.getId());
            // 6.redis中的token是否存在；
            if (redisToken == null) {
                ResponseResult result = ResponseResult.FAIL(CodeEnum.TOKEN_IS_EXPIRED);
                ResponseUtils.write(response, JSONUtils.toJSON(result));
            }
            // 7.请求的token与redis中的token比对；
            if (!token.equals(redisToken)) {
                ResponseResult result = ResponseResult.FAIL(CodeEnum.TOKEN_IS_NONE_MATCH);
                ResponseUtils.write(response, JSONUtils.toJSON(result));
            }
            // 8. 告诉SpringSecurity放行；
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(tUser, tUser.getLoginPwd(), tUser.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

            // 9. 刷新token； 用户一直在操作的时候 token不会失效
            // 异步处理（更好的方式，使用线程池去执行）
            final Integer userId = tUser.getId();
            final boolean rememberMe = Boolean.parseBoolean(request.getHeader("rememberMe"));
            threadPoolTaskExecutor.execute(() -> {
                if (rememberMe) {
                    redisService.expire(Constants.REDIS_JWT_KEY + userId, Constants.EXPIRE_TIME, TimeUnit.SECONDS);
                } else {
                    redisService.expire(Constants.REDIS_JWT_KEY + userId, Constants.DEFAULT_EXPIRE_TIME, TimeUnit.SECONDS);
                }
            });

            // 验证jwt通过了 ，让Filter链继续执行，也就是继续执行下一个Filter
            filterChain.doFilter(request, response);
            // 10. 过滤器放行；
        }

    }
}
