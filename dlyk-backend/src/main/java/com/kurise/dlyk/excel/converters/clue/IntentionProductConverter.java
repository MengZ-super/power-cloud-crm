package com.kurise.dlyk.excel.converters.clue;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.kurise.dlyk.service.ProductService;
import com.kurise.dlyk.utils.SpringContextHolder;

public class IntentionProductConverter implements Converter<Integer> {
    private ProductService getProductService() {
        return SpringContextHolder.getBean(ProductService.class);
    }

    @Override
    public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        String cellAppellationName = cellData.getStringValue();
        ProductService productService = getProductService();
        return productService.getProductIdByName(cellAppellationName);
    }
}
