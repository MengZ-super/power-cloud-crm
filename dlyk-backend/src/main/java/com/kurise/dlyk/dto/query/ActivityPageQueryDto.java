package com.kurise.dlyk.dto.query;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

@Data
public class ActivityPageQueryDto implements Serializable {

    private String owner;

    private String name;

    private Date startTime;

    private Date endTime;

    private BigDecimal cost;

    private Date createTime;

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

    /**
     * 生成缓存唯一键
     * 包含所有查询条件+分页参数
     */
    public String cacheKey() {
        // 线程安全的日期格式化（每次调用new实例）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        return String.format("%s:%s:%s:%s:%s:%d:%d",
                // 处理String
                Objects.toString(owner, "null"),
                Objects.toString(name, "null"),
                startTime != null ? sdf.format(startTime) : "null",
                endTime != null ? sdf.format(endTime) : "null",
                // BigDecimal特殊处理
                cost != null ? cost.toPlainString() : "null",
                getPage(),
                getPageSize());
    }
}
