package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class RoleUpdateDTO implements Serializable {
    private Integer id;
    private String roleName;
    private String role;
    private String description;
}
