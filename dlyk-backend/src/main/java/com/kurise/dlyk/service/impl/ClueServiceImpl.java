package com.kurise.dlyk.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDTO;
import com.kurise.dlyk.dto.request.ClueToCustomerDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.listener.UploadDataListener;
import com.kurise.dlyk.mapper.TClueMapper;
import com.kurise.dlyk.mapper.TClueRemarkMapper;
import com.kurise.dlyk.mapper.TCustomerMapper;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.pojo.TClueRemark;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import com.kurise.dlyk.vo.ClueDetailsRespVO;
import com.kurise.dlyk.vo.CluePageQueryVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
public class ClueServiceImpl extends ServiceImpl<TClueMapper, TClue> implements ClueService {

    @Autowired
    private TClueMapper clueMapper;

    @Autowired
    private TClueRemarkMapper clueRemarkMapper;

    @Autowired
    private TCustomerMapper customerMapper;

    /**
     * 线索Excel导入
     *
     * @param inputStream
     * @return
     */
    @Override
    public ResponseResult uploadClueExcel(InputStream inputStream) {
        // 链式编程，3个参数, 第一个参数是要读取的Excel文件，第二个参数是Excel模板类，第三个参数是文件读取的监听器
        EasyExcel.read(inputStream, TClue.class, new UploadDataListener(clueMapper))
                .sheet()
                .doRead();
        return ResponseResult.OK();
    }

    /**
     * 手机号是否已经录入过
     *
     * @param phone
     */
    @Override
    public ResponseResult phoneExist(String phone) {
        if (phone == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        Optional<TClue> tClue = lambdaQuery()
                .eq(TClue::getPhone, phone)
                .oneOpt();
        if (tClue.isPresent()) {
            return ResponseResult.FAIL(CodeEnum.PHONE_EXIST);
        }
        return ResponseResult.OK();
    }

    /**
     * 录入线索
     *
     * @param dto
     */
    @Override
    public ResponseResult addClue(ClueAddDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TClue tClue = new TClue();
        BeanUtils.copyProperties(dto, tClue);
        // 换个写法
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // 匿名接口直接返回
        if (authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }
        if (Optional.ofNullable(authentication).isPresent()) {
            TUser user = (TUser) authentication.getPrincipal();
            tClue.setOwnerId(user.getId());
        }
        return Db.save(tClue) ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 根据线索Id查询详情
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getClueById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        ClueDetailsRespVO clueDetailsRespVO = clueMapper.getClueById(id);
        return ResponseResult.OK(clueDetailsRespVO);
    }

    /**
     * 根据线索Id删除线索
     *
     * @param id
     * @return
     */
    @Transactional
    @Override
    public ResponseResult deleteClueById(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        // 1. 删除线索对应的所有备注
        List<TClueRemark> tClueRemarks = clueRemarkMapper.selectList(new LambdaQueryWrapper<>(TClueRemark.class)
                .eq(TClueRemark::getClueId, id).select(TClueRemark::getId));
        if (!tClueRemarks.isEmpty()) {
            for (TClueRemark tClueRemark : tClueRemarks) {
                // 自定义SQL 物理删除
                clueRemarkMapper.removeByIdNotDeleted(tClueRemark.getId());
            }
        }
        // todo
        // 3. 删除客户备注表数据
        // 4. 删除客户表数据
        // 2. 根据Id删除线索
        int deleted = clueMapper.deleteById(id);

        return deleted >= 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 线索转客户
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult transToCustomer(ClueToCustomerDTO dto) {
        if (dto.getClueId() == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TCustomer tCustomer = new TCustomer();
        BeanUtils.copyProperties(dto, tCustomer);
        return customerMapper.insert(tCustomer) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 线索管理分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    @Cacheable(value = "clueCache", key = "#pageQueryDto.hashCode()")
    public ResponseResult list(BasePageQueryDto pageQueryDto) {
        if (pageQueryDto == null) {
            return ResponseResult.FAIL(CodeEnum.PAGE_IS_EMPTY);
        }
        pageQueryDto.checkParam();

        IPage<TClue> page = new Page<>(pageQueryDto.getPage(), pageQueryDto.getPageSize());
        LambdaQueryWrapper<TClue> wrapper = new LambdaQueryWrapper<>();
        // 拼接SQL片段
        IPage<CluePageQueryVO> resultPage = clueMapper.selectCluePageWithJoin(page, wrapper);

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(resultPage.getCurrent());
        result.setPageSize(resultPage.getSize());
        result.setRecords(resultPage.getRecords());
        result.setTotal(resultPage.getTotal());

        return ResponseResult.OK(result);
    }
}
