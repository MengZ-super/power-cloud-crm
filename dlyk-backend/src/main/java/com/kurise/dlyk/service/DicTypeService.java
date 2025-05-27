package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.pojo.TDicType;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.ResponseResult;

import java.util.List;

public interface DicTypeService extends IService<TDicType> {

    /**
     * 查询所有字典值
     *
     * @return 字典值列表
     */
    List<TDicType> selectAllDicValue();

    List<TDicType> refreshAllDicValue();

    /**
     * 根据字典类型查询字典值 一个字典类型对应多个字典值
     * @param typeCode
     * @return
     */
    List<TDicValue> getDicValuesByType(String typeCode);

    /**
     * 根据字典类型和字典名称查询字典id
     * @param typeCode
     * @param name
     * @return
     */
    Integer getDicIdByName(String typeCode, String name);

    ResponseResult listByPage(BasePageQueryDto dto);

    /**
     * 获取所有字典类型名称
     * @return
     */
    ResponseResult getDicTypeName();

}
