package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.TranUpdateReqDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * 交易管理
 */
@RestController
@RequestMapping("/tran")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    /**
     * 分页查询
     *
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
        return transactionService.list(dto);
    }

    /**
     * 查询单个交易
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getById(@PathVariable Integer id) throws Exception {
        return transactionService.getById(id);
    }

    /**
     * 录入交易 excel
     *
     * @param file
     * @return
     */
    @PostMapping
    public ResponseResult addExcel(MultipartFile file) throws IOException {
        return transactionService.addExcel(file.getInputStream());
    }

    /**
     * 更新交易
     *
     * @param dto
     * @return
     */
    @PutMapping
    public ResponseResult update(@RequestBody TranUpdateReqDTO dto) {
        return transactionService.update(dto);
    }

    /**
     * 删除单个交易
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult deleteById(@PathVariable Integer id) {
        return transactionService.deleteById(id);
    }

    /**
     * 批量删除交易
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    public ResponseResult deleteBatch(@RequestBody List<Integer> ids) {
        return transactionService.deleteBatch(ids);
    }
}
