package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.TActivity;
import lombok.Data;

@Data
public class ActivityDetailsRespVO extends TActivity {

    /**
     * 该条活动记录的创建人
     */
    private String createActivityUser;

    /**
     * 该条活动记录的最近编辑人
     */
    private String editActivityUser;
}
