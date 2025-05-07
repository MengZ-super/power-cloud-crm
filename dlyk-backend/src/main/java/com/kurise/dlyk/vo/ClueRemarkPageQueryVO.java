package com.kurise.dlyk.vo;

import lombok.Data;

import java.util.Date;
@Data
public class ClueRemarkPageQueryVO {
    /**
     * 主键，自动增长，线索备注ID
     */
    private Integer id;

    /**
     * 线索ID
     */
    private Integer clueId;

    /**
     * 跟踪方式
     */
    private String noteWay;

    /**
     * 跟踪内容
     */
    private String noteContent;

    /**
     * 跟踪时间
     */
    private Date createTime;

    /**
     * 跟踪人
     */
    private String createBy;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 编辑人
     */
    private String editBy;
}
