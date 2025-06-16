package com.kurise.dlyk.dto.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

@Data
@Schema(description = "活动分页查询参数DTO")  // 类级别描述
public class ActivityPageQueryDto implements Serializable {

    @Schema(description = "活动负责人", example = "张三")
    private String owner;

    @Schema(description = "活动名称", example = "促销活动")
    private String name;

    @Schema(description = "活动开始时间", example = "2023-01-01 00:00:00")
    private Date startTime;

    @Schema(description = "活动结束时间", example = "2023-12-31 23:59:59")
    private Date endTime;

    @Schema(description = "活动成本（元）", example = "5000.00")
    private BigDecimal cost;

    @Schema(description = "创建时间", example = "2023-01-01 12:00:00")
    private Date createTime;

    @Schema(description = "页码（从1开始）", example = "1")
    private Integer page;

    @Schema(description = "每页条数", example = "10")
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
