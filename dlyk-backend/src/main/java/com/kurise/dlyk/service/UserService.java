package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.UserAddOrUpdateDTO;
import com.kurise.dlyk.dto.request.UserPasswordUpdateDTO;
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
    PageResponseResult selectPage(BasePageQueryDto pageQueryDto);

    TUser getById(Integer id);

    void addUser(UserAddOrUpdateDTO userAddOrUpdateDto);

    boolean updateUser(UserAddOrUpdateDTO userAddOrUpdateDto);

    void deleteUserById(Integer id);

    ResponseResult batchDelUser(List<Integer> ids);
    /**
     * 更新密码
     *
     * @return
     */
    ResponseResult updatePwd(UserPasswordUpdateDTO dto);
}
