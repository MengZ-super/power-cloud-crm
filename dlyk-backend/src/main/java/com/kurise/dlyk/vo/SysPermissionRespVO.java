package com.kurise.dlyk.vo;

import lombok.Data;

import java.util.List;

@Data
public class SysPermissionRespVO {
    private Integer id;
    private String name;
    private String code;
    private String url;
    private String type; // menu/button
    private Integer parentId;
    private Integer orderNo;
    private String icon;
    private String component;
    private List<SysPermissionRespVO> children; // 子节点
}