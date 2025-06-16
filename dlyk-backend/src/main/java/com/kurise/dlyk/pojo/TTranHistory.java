package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 交易历史记录表
 * t_tran_history
 */
@Data
@Schema(description = "交易历史记录实体")
public class TTranHistory implements Serializable {
    @Schema(description = "主键，自动增长，交易记录ID", example = "1")
    private Integer id;

    @Schema(description = "关联的交易ID", example = "1001", required = true)
    private Integer tranId;

    @Schema(description = "交易阶段(字典值)", example = "2", required = true)
    private Integer stage;

    @Schema(description = "交易金额(元)", example = "50000.00", required = true)
    private BigDecimal money;

    @Schema(description = "交易预计成交时间", example = "2023-12-31", required = true)
    private Date expectedDate;

    @Schema(description = "创建时间", example = "2023-01-01 12:00:00")
    private Date createTime;

    @Schema(description = "创建人ID", example = "1001")
    private Integer createBy;

    @Schema(description = "逻辑删除标志(0-未删除,1-已删除)", example = "0")
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}