package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.CustomerRemarkAddOrUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerRemarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customerRemark")
public class CustomerRemarkController {

    @Autowired
    private CustomerRemarkService customerRemarkService;
    /**
     * 分页查询
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(Integer customerId,BasePageQueryDto dto) {
        return customerRemarkService.listByPage(customerId,dto);
    }

    /**
     * 新增
     * @param dto
     * @return
     */
    @PostMapping
    public ResponseResult add(@RequestBody CustomerRemarkAddOrUpdateDTO dto) {
        return customerRemarkService.add(dto);
    }

    /**
     * 修改
     * @param dto
     * @return
     */
    @PutMapping
    public ResponseResult update(@RequestBody CustomerRemarkAddOrUpdateDTO dto) {
        return customerRemarkService.update(dto);
    }

    /**
     * 根据Id查询客户备注
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getById(@PathVariable Integer id) {
        return customerRemarkService.getById(id);
    }

    /**
     * 单个删除
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult deleteById(@PathVariable Integer id) {
        return customerRemarkService.deleteById(id);
    }

    /**
     * 批量删除
     * @param ids
     * @return
     */
    @DeleteMapping
    public ResponseResult deleteBatch(@RequestBody List<Integer> ids) {
        return customerRemarkService.deleteBatch(ids);
    }
}
