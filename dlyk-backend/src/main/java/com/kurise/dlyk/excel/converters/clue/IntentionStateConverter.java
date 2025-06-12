package com.kurise.dlyk.excel.converters.clue;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.kurise.dlyk.enums.DicEnum;
import com.kurise.dlyk.service.DicTypeService;
import com.kurise.dlyk.utils.SpringContextHolder;

public class IntentionStateConverter implements Converter<Integer>  {

    private DicTypeService getDicTypeService() {
        return SpringContextHolder.getBean(DicTypeService.class);
    }

    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        String name = cellData.getStringValue();
        DicTypeService dicTypeService = getDicTypeService();
        return dicTypeService.getDicIdByName(DicEnum.INTENTIONSTATE.getCode(), name);
    }
}
