package com.kurise.dlyk.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "分页响应结果")
public class PageResponseResult implements Serializable {
    @Schema(description = "当前页码", example = "1", required = true)
    private Long currentPage;

    @Schema(description = "每页记录数", example = "10", required = true)
    private Long pageSize;

    @Schema(description = "总记录数", example = "100", required = true)
    private Long total;

    @Schema(description = "分页数据列表", required = true)
    private List records;
}