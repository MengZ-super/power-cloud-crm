/**
 * 数据汇总统计接口
 * 用于展示市场活动、线索、客户及交易的综合统计数据
 */
export interface ISummaryData {
    /** 有效的市场活动总数（过滤后的数量） */
    effectiveActivityCount: number;

    /** 总的市场活动数（包括无效活动） */
    totalActivityCount: number;

    /** 线索总数（潜在客户） */
    totalClueCount: number;

    /** 已转化的客户总数 */
    totalCustomerCount: number;

    /** 成功的交易金额（单位：元） */
    successTranAmount: number ;

    /** 总交易金额（包含失败交易） */
    totalTranAmount: number ;
}