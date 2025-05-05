package com.kurise.dlyk.service;

public interface ProductService {
    /**
     * 根据产品名称获取产品id
     * @param name
     * @return
     */
    Integer getProductIdByName(String name);
}
