package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.result.PageResponseResult;
import lombok.Data;

import java.util.List;

@Data
public class ActivityRemarkListRespVO extends TActivityRemark {

    private String createUser;

    private String editUser;

}
