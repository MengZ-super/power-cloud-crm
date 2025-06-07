package com.kurise.dlyk.config.mybatisplus;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.kurise.dlyk.pojo.TUser;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.Optional;

@Slf4j
@Component
public class MybatisPlusMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("开始插入填充...");
        this.strictInsertFill(metaObject, "createBy", Integer.class, getCurrentId());
        this.strictInsertFill(metaObject, "createTime", Date.class, new Date());
        this.strictUpdateFill(metaObject, "editTime", Date.class, new Date());
        this.strictUpdateFill(metaObject, "editBy", Integer.class, getCurrentId());
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("开始更新填充...");
        this.strictUpdateFill(metaObject, "editBy", Integer.class, getCurrentId());
        this.strictUpdateFill(metaObject, "editTime", Date.class, new Date());
    }

    /**
     * 从上下文中获取当前用户登录的用户Id 如果使用到 SpringSecurity
     *
     * @return
     */
    private Integer getCurrentId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // 匿名接口直接返回
        if (authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }

        if (Optional.ofNullable(authentication).isPresent()) {
            TUser user = (TUser) authentication.getPrincipal();
            return user.getId();
        }

        return null;
    }
}