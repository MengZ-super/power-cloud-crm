package com.kurise.dlyk.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CustomerRemarkRespVO implements Serializable {
    /**
     * 客户备注ID
     */
    private Integer id;

    /**
     * 客户ID
     */
    private Integer customerId;

    /**
     * 跟踪方式ID
     */
    private Integer noteWayId;
    /**
     * 跟踪方式
     */
    private String noteWay;

    /**
     * 跟踪内容
     */
    private String noteContent;

    /**
     * 跟踪人
     */
    private String createBy;

    /**
     * 跟踪时间
     */
    private Date createTime;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 编辑人
     */
    private String editBy;
}
