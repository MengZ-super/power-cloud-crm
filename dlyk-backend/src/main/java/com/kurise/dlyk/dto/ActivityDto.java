package com.kurise.dlyk.dto;

import com.kurise.dlyk.pojo.TActivity;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 新增或编辑活动 DTO
 */
@Data
public class ActivityDto  implements Serializable {

    private Integer id;

    private Integer ownerId;

    private String name;

    private Date startTime;

    private Date endTime;

    private BigDecimal cost;

    private String description;

    private List<String> noteContent;
}
