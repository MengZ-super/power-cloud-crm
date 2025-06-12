package com.kurise.dlyk.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.TranUpdateReqDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.listener.TranUploadDataListener;
import com.kurise.dlyk.mapper.TClueMapper;
import com.kurise.dlyk.mapper.TCustomerMapper;
import com.kurise.dlyk.mapper.TTranMapper;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.pojo.TTran;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.TransactionService;
import com.kurise.dlyk.vo.TranInfoRespVO;
import com.kurise.dlyk.vo.TranPageQueryVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TTranMapper tranMapper;

    @Autowired
    private TCustomerMapper customerMapper;

    @Autowired
    private TClueMapper clueMapper;

    /**
     * 分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult list(BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();

        IPage<TTran> iPage = new Page<>(dto.getPage(), dto.getPageSize());

        IPage<TranPageQueryVO> resultPage = tranMapper.selectTransByPage(iPage);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }

    /**
     * 根据id查询交易
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getById(Integer id) throws Exception {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TTran tTran = tranMapper.selectById(id);
        if (tTran == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }

        /*
             写法一
             Integer clueId = customerMapper.selectById(tTran.getCustomerId()).getClueId();
             String fullName = clueMapper.selectById(clueId).getFullName();
        */

        // 查询交易的用户的姓名  写法二。 map方法的作用是数据转换和映射
        String customerName = Optional.ofNullable(tTran.getCustomerId())
                .map(customerId -> customerMapper.selectById(customerId))
                .map(customer -> clueMapper.selectById(customer.getClueId()))
                .map(TClue::getFullName)
                .orElseThrow(() -> new Exception(CodeEnum.DATA_NOT_EXIST.getMsg()));

        TranInfoRespVO tranInfoRespVO = new TranInfoRespVO();
        BeanUtils.copyProperties(tTran, tranInfoRespVO);
        tranInfoRespVO.setCustomer(customerName);

        return ResponseResult.OK(tranInfoRespVO);
    }

    /**
     * @param inputStream
     * @return
     */
    @Override
    @Transactional
    public ResponseResult addExcel(InputStream inputStream) {
        EasyExcel.read(inputStream, TTran.class, new TranUploadDataListener(tranMapper))
                .sheet()
                .doRead();
        return ResponseResult.OK();
    }

    /**
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult update(TranUpdateReqDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TTran tTran = tranMapper.selectById(dto.getId());
        BeanUtils.copyProperties(dto, tTran);
        return tranMapper.updateById(tTran) > 0 ? ResponseResult.OK() : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);

    }

    /**
     * 删除
     * @param id
     * @return
     */
    @Override
    @Transactional
    public ResponseResult deleteById(Integer id) {
        if (tranMapper.selectById(id) == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }
        return tranMapper.deleteById(id) > 0 ? ResponseResult.OK() : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
    }

    /**
     * 批量删除
     * @param ids
     * @return
     */
    @Override
    @Transactional
    public ResponseResult deleteBatch(List<Integer> ids) {
        if (ids.isEmpty()) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        return tranMapper.deleteByIds(ids) > 0 ? ResponseResult.OK() : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
    }
}
