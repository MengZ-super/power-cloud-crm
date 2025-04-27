package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.TActivity;
import lombok.Data;

import java.util.List;

@Data
public class ActivityDetailsRespVO extends TActivity {

    /**
     * 活动备注
     */
    private List<String> noteContent;
}
