package com.kurise.dlyk.config;

import com.kurise.dlyk.config.handler.MyAccessDeniedHandler;
import com.kurise.dlyk.config.handler.MyAuthenticationFailureHandler;
import com.kurise.dlyk.config.handler.MyAuthenticationSuccessHandler;
import com.kurise.dlyk.config.handler.MyLogoutSuccessHandler;
import com.kurise.dlyk.constants.Constants;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@EnableMethodSecurity // 开启方法级别的权限检查
@Configuration
public class SpringSecurityConfig {

    @Autowired
    private MyAuthenticationSuccessHandler myAuthenticationSuccessHandler;

    @Autowired
    private MyAuthenticationFailureHandler myAuthenticationFailureHandler;

    @Resource
    private TokenVerifyFilterConfig tokenVerifyFilter;

    @Autowired
    private MyAccessDeniedHandler myAccessDeniedHandler;

    @Bean //
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity, CorsConfigurationSource configurationSource, MyLogoutSuccessHandler myLogoutSuccessHandler) throws Exception {
        return httpSecurity.formLogin(formLogin -> {
                    formLogin.loginProcessingUrl(Constants.LOGIN_URI)
                            // 对应User实体的账号
                            .usernameParameter("loginAct")
                            .passwordParameter("loginPwd")
                            .successHandler(myAuthenticationSuccessHandler)
                            .failureHandler(myAuthenticationFailureHandler);
                })
                .authorizeHttpRequests((authorize) -> {
                    authorize.requestMatchers(
                                    Constants.LOGIN_URI,
                                    // 单独列出所有需要放行的 Knife4j 相关路径
                                    "/doc.html",
                                    "/v3/api-docs",
                                    "/v3/api-docs/**",
                                    "/swagger-ui/**",
                                    "/swagger-ui.html",
                                    "/swagger-resources",
                                    "/swagger-resources/**",
                                    "/webjars/**",
                                    "/favicon.ico"
                            ).permitAll()
                            .anyRequest().authenticated();
                })
                // 禁用跨站请求伪造【默认防护方式不适用于现代架构所以禁用，而且前端每次请求都要手动处理 _csrf Token，增加复杂度】
                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement((session) -> {
                    // session创建策略
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS); // 无session状态，也就是禁用session
                })

                // 添加自定义的Filter
                .addFilterBefore(tokenVerifyFilter, LogoutFilter.class)


                // 支持跨域请求
                .cors((cors) -> {
                    cors.configurationSource(configurationSource);
                })
                // 退出登录
                .logout(logout -> {
                    logout.logoutUrl(Constants.LOGOUT_URI)
                            .logoutSuccessHandler(myLogoutSuccessHandler);
                })

                // 这个是没有权限访问时触发
                .exceptionHandling((exceptionHandling) -> {
                    exceptionHandling.accessDeniedHandler(myAccessDeniedHandler);
                })

                .build();
    }

    /**
     * 跨域配置
     *
     * @return
     */
    @Bean
    public CorsConfigurationSource configurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // 允许任何来源，http://localhost:8081
        configuration.setAllowedOrigins(Arrays.asList("*"));
        // 允许任何请求方法，post、get、put、delete
        configuration.setAllowedMethods(Arrays.asList("*"));
        // 允许任何的请求头
        configuration.setAllowedHeaders(Arrays.asList("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
