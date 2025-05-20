/**
 * 线索转换客户类型
 */
export interface ClueToCustomer {
    /**
     * 线索Id
     */
    clueId?: number;
    /**
     * 意向产品编号
     */
    product?: number;
    /**
     * 客户描述
     */
    description?: string;
    /**
     * 下次联系时间
     */
    nextContactTime?: Date;
}