package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.dto.UserDto;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    /**
     * 用户分页查询
     * @param pageQueryDto
     * @return
     */
    PageResponseResult selectPage(PageQueryDto pageQueryDto);

    TUser getById(Integer id);

    void addUser(UserDto userDto);

    void updateUser(UserDto userDto);

    void deleteUserById(Integer id);

    ResponseResult batchDelUser(List<Integer> ids);
}
