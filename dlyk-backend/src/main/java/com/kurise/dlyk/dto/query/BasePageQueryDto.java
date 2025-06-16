package com.kurise.dlyk.dto.query;

import com.kurise.dlyk.pojo.TUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.Serializable;

/**
 * 分页查询
 */
@Data
@Schema(description = "基础分页查询参数")
public class BasePageQueryDto implements Serializable {

    @Schema(description = "页码(从1开始)", example = "1", required = true)
    private Integer page;

    @Schema(description = "每页记录数", example = "10", required = true)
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
        return user.getName() + ":" + this.page + ":" + this.pageSize;
    }

}
