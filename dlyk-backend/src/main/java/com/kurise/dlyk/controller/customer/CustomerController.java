package com.kurise.dlyk.controller.customer;

import com.alibaba.excel.EasyExcel;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/customer")
@Tag(name = "客户管理")
public class CustomerController {


    @Autowired
    private CustomerService customerService;

    /**
     * 客户列表分页查询
     *
     * @return
     */
    @GetMapping
    @Cacheable(value = "customerList", key = "#dto.cacheKey()")
    @Operation(summary = "客户分页查询")
    public ResponseResult list(@Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return customerService.getList(dto);
    }

    /**
     * 客户信息导出为Excel
     *
     * @param response
     * @param ids
     * @throws IOException
     */
    @GetMapping("/exportExcel")
    @Operation(summary = "导出客户Excel")
    public void exportExcel(HttpServletResponse response,
                            @Parameter(description = "客户ID列表(多个ID用逗号分隔)", example = "1,2,3")
                            @RequestParam(value = "ids", required = false) String ids) throws IOException {
        // 1. 告诉浏览器用什么软件打开此文件
        response.setContentType("application/vnd.ms-excel");
        // 2. 下载文件的默认名称
        response.setHeader("Content-Disposition", "attachment;filename="
                + URLEncoder.encode(Constants.CUSTOMER_INFORMATION_DATA + LocalDate.now(), StandardCharsets.UTF_8));

        List<String> idList;
        if (!StringUtils.hasText(ids)) {
            idList = new ArrayList<>();
        } else {
            idList = Arrays.asList(ids.split(","));
        }
        List<CustomerExcel> customerList = customerService.selectCustomerByExcel(idList);

        EasyExcel.write(response.getOutputStream(), CustomerExcel.class)
                .sheet()
                .doWrite(customerList);
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取客户详情")
    public ResponseResult getById(
            @PathVariable("id") @Parameter(description = "客户ID", example = "1", required = true) Integer id) {
        return customerService.getCustomerById(id);
    }
}
