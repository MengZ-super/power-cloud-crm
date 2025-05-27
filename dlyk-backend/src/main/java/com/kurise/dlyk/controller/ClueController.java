package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDTO;
import com.kurise.dlyk.dto.request.ClueToCustomerDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/clue")
public class ClueController {

    @Autowired
    private ClueService clueService;

    /**
     * 线索管理分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @PreAuthorize("hasAuthority('clue:list')")
    @GetMapping
    public ResponseResult list(BasePageQueryDto pageQueryDto) {
        return clueService.list(pageQueryDto);
    }

    /**
     * 线索Excel导入
     * file要与前端的 formData的 name相同 否则接收不到
     *
     * @param file
     * @return
     */
    @PreAuthorize("hasAuthority('clue:import')")
    @PostMapping("/upload")
    public ResponseResult uploadClueExcel(MultipartFile file) throws IOException {
        return clueService.uploadClueExcel(file.getInputStream());
    }

    /**
     * 验证手机号是否已经录入过
     *
     * @param phone
     */
    @GetMapping("/phone")
    public ResponseResult phoneExist(String phone) {
        return clueService.phoneExist(phone);
    }

    /**
     * 录入线索
     *
     * @param dto
     */
    @PreAuthorize(value = "hasAuthority('clue:add')")
    @PostMapping
    public ResponseResult addClue(@RequestBody ClueAddDTO dto) {
        return clueService.addClue(dto);
    }

    /**
     * 根据线索Id查询详情
     *
     * @param id
     * @return
     */
    @PreAuthorize(value = "hasAuthority('clue:view')")
    @GetMapping("/{id}")
    public ResponseResult getClueById(@PathVariable Integer id) {
        return clueService.getClueById(id);
    }


    /**
     * 线索转客户
     *
     * @param dto
     * @return
     */
    @PostMapping("/transToCustomer")
    public ResponseResult transToCustomer(@RequestBody ClueToCustomerDTO dto) {
        return clueService.transToCustomer(dto);
    }

    /**
     * 根据线索Id删除线索
     *
     * @param id
     * @return
     */
    @PreAuthorize("hasAuthority('clue:delete')")
    @DeleteMapping("/{id}")
    public ResponseResult deleteClueById(@PathVariable Integer id) {
        return clueService.removeById(id) ? ResponseResult.OK() : ResponseResult.FAIL();
    }

}
