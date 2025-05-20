package com.kurise.dlyk.controller;

import com.alibaba.excel.EasyExcel;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerService;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.reflection.ArrayUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/customer")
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
    public ResponseResult list(BasePageQueryDto dto) {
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
    public void exportExcel(HttpServletResponse response
            , @RequestParam(value = "ids", required = false) String ids) throws IOException {
        // 1. 告诉浏览器用什么软件打开此文件
        response.setContentType("application/vnd.ms-excel");
        // 2. 下载文件的默认名称
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(Constants.CUSTOMER_INFORMATION_DATA + LocalDate.now(), StandardCharsets.UTF_8));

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

}
