package com.kurise.dlyk.customer;

import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.service.CustomerService;
import com.kurise.dlyk.utils.JSONUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Slf4j
public class CustomerServiceTest {

    @Autowired
    private CustomerService customerService;

    @Test
    void getCustomerExcelTest() {
        List<String> idList = List.of("1", "2", "3");
        List<CustomerExcel> customerExcels = customerService.selectCustomerByExcel(idList);
        String json = JSONUtils.toJSON(customerExcels);
        log.info(json);
    }
}
