package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class ActivityRemarkDto implements Serializable {

    private Integer id;

    private String noteContent;
}
