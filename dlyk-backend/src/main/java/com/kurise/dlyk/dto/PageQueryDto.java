package com.kurise.dlyk.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 分页查询
 */
@Data
public class PageQueryDto implements Serializable {

    private Integer page;

    private Integer pageSize;

    public void checkParam() {
        if (this.page == null || this.page < 0) {
            setPage(1);
        }
        if (this.pageSize == null || this.pageSize < 0 || this.pageSize > 100) {
            setPageSize(10);
        }
    }

}
