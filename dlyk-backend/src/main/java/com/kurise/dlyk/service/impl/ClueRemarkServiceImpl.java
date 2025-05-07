package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.dto.query.ClueRemarkPageQueryDTO;
import com.kurise.dlyk.dto.request.ClueRemarkAddDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TClueRemarkMapper;
import com.kurise.dlyk.pojo.TClueRemark;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueRemarkService;
import com.kurise.dlyk.vo.ClueRemarkPageQueryVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClueRemarkServiceImpl extends ServiceImpl<TClueRemarkMapper, TClueRemark> implements ClueRemarkService {

    @Autowired
    private TClueRemarkMapper clueRemarkMapper;

    /**
     * 添加线索跟踪记录
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult addClueRemark(ClueRemarkAddDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TClueRemark tClueRemark = new TClueRemark();
        BeanUtils.copyProperties(dto, tClueRemark);
        // 0表示正常
        tClueRemark.setDeleted(0);
        return clueRemarkMapper.insert(tClueRemark) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 获取当前的线索跟踪记录-分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult getClueRemarkList(ClueRemarkPageQueryDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        if (dto.getClueId()==null){
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();
        LambdaQueryWrapper<TClueRemark> wrapper = new LambdaQueryWrapper<TClueRemark>()
                .eq(TClueRemark::getDeleted, 0)
                .eq(TClueRemark::getClueId, dto.getClueId());

        IPage<TClueRemark> page = new Page<>(dto.getPage(), dto.getPageSize());
        IPage<ClueRemarkPageQueryVO> clueRemarkPageQueryVos = clueRemarkMapper.selectByPage(page,wrapper);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(clueRemarkPageQueryVos.getCurrent());
        result.setRecords(clueRemarkPageQueryVos.getRecords());
        result.setPageSize(clueRemarkPageQueryVos.getSize());
        result.setTotal(clueRemarkPageQueryVos.getTotal());

        return ResponseResult.OK(result);
    }
}
