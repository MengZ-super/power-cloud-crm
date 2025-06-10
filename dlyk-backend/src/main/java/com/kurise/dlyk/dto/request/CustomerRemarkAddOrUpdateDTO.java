package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class CustomerRemarkAddOrUpdateDTO implements Serializable {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 客户id
     */
    private Integer customerId;
    /**
     * 跟踪方式
     */
    private Integer noteWayId;
    /**
     * 跟踪内容
     */
    private String noteContent;
}
