package com.kurise.dlyk.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.listener.UploadDataListener;
import com.kurise.dlyk.mapper.TClueMapper;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import com.kurise.dlyk.vo.CluePageQueryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class ClueServiceImpl implements ClueService {

    @Autowired
    private TClueMapper clueMapper;

    /**
     * 线索Excel导入
     *
     * @param inputStream
     * @return
     */
    @Override
    public ResponseResult uploadClueExcel(InputStream inputStream) {
        //链式编程，3个参数, 第一个参数是要读取的Excel文件，第二个参数是Excel模板类，第三个参数是文件读取的监听器
        EasyExcel.read(inputStream, TClue.class, new UploadDataListener(clueMapper))
                .sheet()
                .doRead();
        return ResponseResult.OK();
    }

    /**
     * 线索管理分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    @Cacheable(value = "clueCache", key = "#pageQueryDto.hashCode()")
    public ResponseResult list(PageQueryDto pageQueryDto) {
        if (pageQueryDto == null) {
            return ResponseResult.FAIL(CodeEnum.PAGE_IS_EMPTY);
        }
        pageQueryDto.checkParam();

        IPage<TClue> page = new Page<>(pageQueryDto.getPage(), pageQueryDto.getPageSize());
        LambdaQueryWrapper<TClue> wrapper = new LambdaQueryWrapper<>();
        // 拼接SQL片段
        IPage<CluePageQueryVO> resultPage = clueMapper.selectCluePageWithJoin(page,wrapper);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }
}
