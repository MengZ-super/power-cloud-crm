package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.TUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsRespVO extends TUser {

    private String createUser;

    private String editUser;
}
