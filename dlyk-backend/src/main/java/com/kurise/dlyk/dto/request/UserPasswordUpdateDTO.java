package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserPasswordUpdateDTO implements Serializable {

    private String oldPassword;
    private String newPassword;
    private String confirmPassword;

    private static final long serialVersionUID = 1L;
}
