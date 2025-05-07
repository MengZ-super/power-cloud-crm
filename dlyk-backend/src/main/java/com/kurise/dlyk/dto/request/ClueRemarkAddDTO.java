package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 线索跟踪DTO
 */
@Data
public class ClueRemarkAddDTO implements Serializable {
    /**
     * 线索ID
     */
    private Integer clueId;

    /**
     * 跟踪方式
     */
    private Integer noteWay;

    /**
     * 跟踪内容
     */
    private String noteContent;

}
