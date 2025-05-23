package com.kurise.dlyk.echarts;

import lombok.Builder;
import lombok.Data;

/**
 * 销售漏斗图数据
 *
 * @author kurise
 */
@Data
@Builder
public class SaleFunnelData {
    private Integer value;
    private String name;
}
