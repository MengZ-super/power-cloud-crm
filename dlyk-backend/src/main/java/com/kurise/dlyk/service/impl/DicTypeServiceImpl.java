package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.mapper.TDicTypeMapper;
import com.kurise.dlyk.pojo.TDicType;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.service.DicTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class DicTypeServiceImpl extends ServiceImpl<TDicTypeMapper, TDicType> implements DicTypeService {

    @Autowired
    private TDicTypeMapper dicTypeMapper;


    /**
     * 刷新字典数据
     *
     * @return
     */
    @Override
    @CachePut(value = "dicCache", key = "'allDicValues'")
    public List<TDicType> refreshAllDicValue() {
        // 强制刷新缓存
        return dicTypeMapper.selectAll();
    }

    @Override
    @Cacheable(value = "dicCache", key = "'allDicValues'")
    public List<TDicType> selectAllDicValue() {
        return dicTypeMapper.selectAll();
    }

    /**
     * 根据字典类型查询字典值（带缓存）
     * 该方法作用：找到的 TDicType 对象中提取 dicValues 列表
     *
     * @param typeCode
     * @return
     */
    @Override
    @Cacheable(value = "dicCache", key = "#typeCode")
    public List<TDicValue> getDicValuesByType(String typeCode) {
        // 从缓存获取全部数据
        List<TDicType> allDicTypes = selectAllDicValue();
        return allDicTypes.stream()
                .filter(dic -> typeCode.equals(dic.getTypeCode()))
                .findFirst()
                .map(TDicType::getDicValues)
                .orElse(Collections.emptyList());
    }

    /**
     * 按字典类型和名称查询 字典值表的ID（带缓存）
     *
     * @param typeCode 字典类型，比如：称呼
     * @param name     字典名称,比如：先生、女士等等
     */
    @Override
    @Cacheable(value = "dicCache", key = "#typeCode+':'+#name")
    public Integer getDicIdByName(String typeCode, String name) {
        // 从缓存获取
        List<TDicValue> dicValues = getDicValuesByType(typeCode);
        return dicValues.stream()
                .filter(dic -> name.equals(dic.getTypeValue()))
                .findFirst()
                .map(TDicValue::getId)
                // 未找到返回 -1
                .orElse(-1);
    }
}
