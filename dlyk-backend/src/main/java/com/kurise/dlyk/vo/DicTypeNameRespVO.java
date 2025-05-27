package com.kurise.dlyk.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DicTypeNameRespVO implements Serializable {
    private Integer id;
    private String typeName;
    private String typeCode;
}
