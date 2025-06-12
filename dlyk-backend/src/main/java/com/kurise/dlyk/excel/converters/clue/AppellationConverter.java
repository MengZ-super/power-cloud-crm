package com.kurise.dlyk.excel.converters.clue;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.kurise.dlyk.enums.DicEnum;
import com.kurise.dlyk.service.DicTypeService;
import com.kurise.dlyk.utils.SpringContextHolder;

/**
 * 称呼转换器:读取Excel文件，有一个名为称呼的表头，对应数据库中的appellation字段，
 * 但是在Excel是字符串，所以需要自定义转换器，比如称呼：先生、女士，需要转换成数据库中的值，比如1、2等等
 * 这样就实现了读取Excel文件的值然后写入数据库了
 */
public class AppellationConverter implements Converter<Integer> {

    private DicTypeService getDicTypeService() {
        return SpringContextHolder.getBean(DicTypeService.class);
    }

    /**
     * @param cellData            excel读取到的单元格数据
     * @param contentProperty
     * @param globalConfiguration
     * @return
     * @throws Exception
     */
    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {

        // 获取单元格数据，如:先生
        String cellAppellationName = cellData.getStringValue();
        DicTypeService dicTypeService = getDicTypeService();
        // 先生是称呼，对应字段：appellation，然后查询appellation字段中的值，如：先生对应的值是1等等
        return dicTypeService.getDicIdByName(DicEnum.APPELLATION.getCode(), cellAppellationName);
    }
}
