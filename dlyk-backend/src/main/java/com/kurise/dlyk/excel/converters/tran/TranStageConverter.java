package com.kurise.dlyk.excel.converters.tran;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.kurise.dlyk.enums.DicEnum;
import com.kurise.dlyk.service.DicTypeService;
import com.kurise.dlyk.utils.SpringContextHolder;

/**
 * 交易阶段转换器
 */
public class TranStageConverter implements Converter<Integer> {
    private DicTypeService getDicTypeService() {
        return SpringContextHolder.getBean(DicTypeService.class);
    }

    /**
     * 读取Excel数据转为 TTran类数据
     *
     * @param cellData
     * @param contentProperty
     * @param globalConfiguration
     * @return
     * @throws Exception
     */
    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        String cellTranStage = cellData.getStringValue();
        DicTypeService dicTypeService = getDicTypeService();
        return dicTypeService.getDicIdByName(DicEnum.STAGE.getCode(), cellTranStage);
    }
}
