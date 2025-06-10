package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.mapper.TCustomerMapper;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerService;
import com.kurise.dlyk.vo.CustomerInfoRespVO;
import com.kurise.dlyk.vo.CustomerPageQueryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl extends ServiceImpl<TCustomerMapper, TCustomer> implements CustomerService {

    @Autowired
    private TCustomerMapper customerMapper;

    /**
     * 客户列表分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult getList(BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        // 设置分页参数
        IPage<CustomerPageQueryVO> page = new Page<>(dto.getPage(), dto.getPageSize());
        // 调用自定义分页查询
        IPage<CustomerPageQueryVO> paged = customerMapper.selectCustomerPage(page);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(paged.getCurrent());
        result.setPageSize(paged.getSize());
        result.setTotal(paged.getTotal());
        result.setRecords(paged.getRecords());

        return ResponseResult.OK(result);
    }

    /**
     * 查询数据库映射到 Excel文件的表头
     *
     * @return
     */
    @Override
    public List<CustomerExcel> selectCustomerByExcel(List<String> idList) {
        return customerMapper.selectCustomerByExcel(idList);
    }

    /**
     * 根据id客户信息查询
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getCustomerById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        CustomerInfoRespVO vo = customerMapper.selectCustomerInfoById(id);
        if (vo == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }
        return ResponseResult.OK(vo);
    }
}
