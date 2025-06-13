package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ProductAddOrUpdateDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TProductMapper;
import com.kurise.dlyk.pojo.TProduct;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl extends ServiceImpl<TProductMapper, TProduct> implements ProductService {
    @Autowired
    private TProductMapper productMapper;

    /**
     * 根据产品名称获取产品id
     *
     * @param name
     * @return
     */
    @Override
    public Integer getProductIdByName(String name) {
        LambdaQueryWrapper<TProduct> eq = new LambdaQueryWrapper<>(TProduct.class)
                .eq(TProduct::getName, name);
        TProduct tProduct = productMapper.selectOne(eq);
        // Excel中有产品名称，但是数据库中没有找到，返回null
        if (tProduct == null) {
            return null;
        }
        return tProduct.getId();
    }

    /**
     * 获取产品名称下拉框数据
     *
     * @return
     */
    @Override
    public ResponseResult getNameOptions() {
        List<TProduct> tProducts = productMapper
                .selectList(new LambdaQueryWrapper<>(TProduct.class)
                        .select(TProduct::getId, TProduct::getName)
                        .orderByAsc(TProduct::getId));
        return ResponseResult.OK(tProducts);
    }

    /**
     * 分页查询
     *
     * @return
     */
    @Override
    public ResponseResult listByPage(BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();

        IPage<TProduct> iPage = new Page<>(dto.getPage(), dto.getPageSize());

        IPage<TProduct> resultPage = productMapper.selectPage(iPage, null);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }

    /**
     * 新增产品
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult addProduct(ProductAddOrUpdateDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TProduct tProduct = new TProduct();
        BeanUtils.copyProperties(dto, tProduct);
        return productMapper.insert(tProduct) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 删除产品
     *
     * @param id
     * @return
     */
    @Override
    @Transactional
    public ResponseResult deleteProduct(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        return productMapper.deleteById(id) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 修改产品
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult updateProduct(ProductAddOrUpdateDTO dto) {
        if (dto == null || dto.getId() == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TProduct tProduct = productMapper.selectById(dto.getId());
        if (tProduct == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }
        BeanUtils.copyProperties(dto, tProduct);
        return productMapper.updateById(tProduct) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 根据id查询产品
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getProductById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        return ResponseResult.OK(productMapper.selectById(id));
    }
}
