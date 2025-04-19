package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    /**
     * 用户分页查询
     * @param pageQueryDto
     * @return
     */
    PageResponseResult selectPage(PageQueryDto pageQueryDto);

    TUser getById(Integer id);
}
