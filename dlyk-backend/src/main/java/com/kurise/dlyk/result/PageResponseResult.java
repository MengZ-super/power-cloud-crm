package com.kurise.dlyk.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResponseResult implements Serializable {
    /**
     * 当前页
     */
    private Long currentPage;
    /**
     * 每页条数
     */
    private Long pageSize;
    /**
     * 总条数
     */
    private Long total;

    /**
     * 数据
     */
    private List records;
}
