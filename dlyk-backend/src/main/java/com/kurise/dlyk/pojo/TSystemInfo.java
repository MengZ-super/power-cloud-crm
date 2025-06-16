package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 系统信息表
 * t_system_info
 */
@Data
@Schema(description = "系统信息实体")
public class TSystemInfo implements Serializable {
    @Schema(description = "主键ID", example = "1")
    private Integer id;

    @Schema(description = "系统编码", example = "CRM_SYSTEM")
    private String systemCode;

    @Schema(description = "系统名称", example = "客户关系管理系统")
    private String name;

    @Schema(description = "系统网址", example = "https://crm.example.com")
    private String site;

    @Schema(description = "系统Logo URL", example = "/static/images/logo.png")
    private String logo;

    @Schema(description = "系统标题", example = "CRM管理系统")
    private String title;

    @Schema(description = "系统描述", example = "企业客户关系管理平台")
    private String description;

    @Schema(description = "系统关键词", example = "CRM,客户管理")
    private String keywords;

    @Schema(description = "网站图标URL", example = "/favicon.ico")
    private String shortcuticon;

    @Schema(description = "联系电话", example = "400-123-4567")
    private String tel;

    @Schema(description = "微信", example = "CRM_Official")
    private String weixin;

    @Schema(description = "联系邮箱", example = "support@example.com")
    private String email;

    @Schema(description = "公司地址", example = "北京市海淀区")
    private String address;

    @Schema(description = "系统版本", example = "1.0.0")
    @TableField("`version`")
    private String version;

    @Schema(description = "维护信息", example = "系统升级中...")
    private String closemsg;

    @Schema(description = "是否开放(1开放,0关闭)", example = "1")
    private String isopen;

    @Schema(description = "创建时间", example = "2023-01-01 12:00:00")
    private Date createTime;

    @Schema(description = "创建人ID", example = "1")
    private Integer createBy;

    @Schema(description = "修改时间", example = "2023-01-02 14:30:00")
    private Date editTime;

    @Schema(description = "修改人ID", example = "2")
    private Integer editBy;

    private static final long serialVersionUID = 1L;
}