package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 交易跟踪记录表
 * t_tran_remark
 */
@Data
@Schema(description = "交易跟踪记录实体")
public class TTranRemark implements Serializable {
    @Schema(description = "主键，自动增长，交易备注ID", example = "1")
    private Integer id;

    @Schema(description = "关联的交易ID", example = "1001", required = true)
    private Integer tranId;

    @Schema(description = "跟踪方式(字典值)", example = "1", required = true)
    private Integer noteWay;

    @Schema(description = "跟踪内容", example = "客户已确认订单，等待付款", required = true)
    private String noteContent;

    @Schema(description = "跟踪时间", example = "2023-01-01 12:00:00")
    private Date createTime;

    @Schema(description = "跟踪人ID", example = "1001")
    private Integer createBy;

    @Schema(description = "编辑时间", example = "2023-01-02 14:30:00")
    private Date editTime;

    @Schema(description = "编辑人ID", example = "1002")
    private Integer editBy;

    @Schema(description = "逻辑删除标志(0-未删除,1-已删除)", example = "0")
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}