package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "新增或编辑活动DTO")
public class ActivityAddOrUpdateDTO implements Serializable {
    @Schema(description = "活动ID（新增时可不传，编辑时必传）", example = "1")
    private Integer id;

    @Schema(description = "负责人ID", example = "123", required = true)
    private Integer ownerId;

    @Schema(description = "活动名称", example = "双十一促销活动", required = true)
    private String name;

    @Schema(description = "活动开始时间", example = "2023-11-11 00:00:00", required = true)
    private Date startTime;

    @Schema(description = "活动结束时间", example = "2023-11-11 23:59:59", required = true)
    private Date endTime;

    @Schema(description = "活动成本（元）", example = "5000.00")
    private BigDecimal cost;

    @Schema(description = "活动描述", example = "年度最大促销活动，全场5折起")
    private String description;

    @Schema(description = "活动备注内容列表", example = "[\"需要提前备货\",\"重点推广商品\"]")
    private List<String> noteContent;
}