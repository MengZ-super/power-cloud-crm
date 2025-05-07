package com.kurise.dlyk.dto.query;

import com.kurise.dlyk.pojo.TUser;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.Serializable;

/**
 * 分页查询
 */
@Data
public class BasePageQueryDto implements Serializable {

    private Integer page;

    private Integer pageSize;

    public void checkParam() {
        if (this.page == null || this.page < 0) {
            setPage(1);
        }
        if (this.pageSize == null || this.pageSize < 0 || this.pageSize > 100) {
            setPageSize(10);
        }
    }

    public String cacheKey() {
        // 从SpringSecurity上下文中获取当前登录用户信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        TUser user = (TUser) authentication.getPrincipal();
        return user.getName()+":"+this.page + ":" + this.pageSize;
    }

}
