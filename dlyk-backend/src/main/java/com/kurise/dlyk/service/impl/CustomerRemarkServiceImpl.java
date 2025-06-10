package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.CustomerRemarkAddOrUpdateDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TCustomerRemarkMapper;
import com.kurise.dlyk.mapper.TDicValueMapper;
import com.kurise.dlyk.pojo.TCustomerRemark;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerRemarkService;
import com.kurise.dlyk.vo.CustomerRemarkRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerRemarkServiceImpl implements CustomerRemarkService {

    @Autowired
    private TCustomerRemarkMapper customerRemarkMapper;

    @Autowired
    private TDicValueMapper dicValueMapper;

    /**
     * 分页查询
     * 注意：只查询当前客户的备注
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult listByPage(Integer customerId, BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();

        Page<CustomerRemarkRespVO> pageObj = new Page<>(dto.getPage(), dto.getPageSize());
        LambdaQueryWrapper<TCustomerRemark> wrapper = new LambdaQueryWrapper<TCustomerRemark>().eq(TCustomerRemark::getCustomerId, customerId);
        IPage<CustomerRemarkRespVO> page = customerRemarkMapper.listByPage(pageObj, wrapper);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(page.getCurrent());
        result.setPageSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setRecords(page.getRecords());

        return ResponseResult.OK(result);

    }

    /**
     * 新增
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult add(CustomerRemarkAddOrUpdateDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TCustomerRemark tCustomerRemark = new TCustomerRemark();
        BeanUtils.copyProperties(dto, tCustomerRemark);
        tCustomerRemark.setNoteWay(dto.getNoteWayId());
        tCustomerRemark.setDeleted(0);
        customerRemarkMapper.insert(tCustomerRemark);

        return ResponseResult.OK();
    }

    /**
     * 修改
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult update(CustomerRemarkAddOrUpdateDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TCustomerRemark tCustomerRemark = customerRemarkMapper.selectById(dto.getId());
        if (tCustomerRemark == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }
        BeanUtils.copyProperties(dto, tCustomerRemark);
        tCustomerRemark.setNoteWay(dto.getNoteWayId());
        customerRemarkMapper.updateById(tCustomerRemark);

        return ResponseResult.OK();
    }

    /**
     * 根据Id查询客户备注
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TCustomerRemark tCustomerRemark = customerRemarkMapper.selectById(id);
        if (tCustomerRemark == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }
        TDicValue tDicValue = dicValueMapper.selectById(tCustomerRemark.getNoteWay());
        CustomerRemarkRespVO vo = new CustomerRemarkRespVO();
        BeanUtils.copyProperties(tCustomerRemark, vo);
        vo.setNoteWay(tDicValue.getTypeValue());
        vo.setNoteWayId(tDicValue.getId());

        return ResponseResult.OK(vo);
    }

    /**
     * 单个删除
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult deleteById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        return customerRemarkMapper.deleteById(id) > 0 ? ResponseResult.OK() : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @Override
    public ResponseResult deleteBatch(List<Integer> ids) {
        if (ids.isEmpty()) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        return customerRemarkMapper.deleteByIds(ids) > 0 ? ResponseResult.OK() : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
    }
}
