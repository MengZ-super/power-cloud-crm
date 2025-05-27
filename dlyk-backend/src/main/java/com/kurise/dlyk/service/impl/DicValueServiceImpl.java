package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TDicValueMapper;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DicValueServiceImpl implements DicValueService {
    @Autowired
    private TDicValueMapper dicValueMapper;

    /**
     * @param dto
     * @return
     */
    @Override
    public ResponseResult listByPage(BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();
        IPage<TDicValue> page = new Page<>(dto.getPage(), dto.getPageSize());
        IPage<TDicValue> resultPage = dicValueMapper.selectPage(page, null);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }

    /**
     * 给定字典代码 查询字典值的所有数据
     *
     * @param typeCode
     * @param dto
     * @return
     */
    @Override
    public ResponseResult getDicValueByTypeCode(String typeCode, BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();
        IPage<TDicValue> resultPage = dicValueMapper.selectPage(
                new Page<>(dto.getPage(), dto.getPageSize()),
                new LambdaQueryWrapper<>(TDicValue.class)
                        .eq(TDicValue::getTypeCode, typeCode)
        );
        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }
}
