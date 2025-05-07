package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.ClueRemarkPageQueryDTO;
import com.kurise.dlyk.dto.request.ClueRemarkAddDTO;
import com.kurise.dlyk.pojo.TClueRemark;
import com.kurise.dlyk.result.ResponseResult;

public interface ClueRemarkService extends IService<TClueRemark> {
    /**
     * 添加线索跟踪记录
     * @param dto
     * @return
     */
    ResponseResult addClueRemark(ClueRemarkAddDTO dto);
    /**
     * 获取当前的线索跟踪记录-分页查询
     * @param clueId
     * @return
     */
    ResponseResult getClueRemarkList(ClueRemarkPageQueryDTO dto);
}
