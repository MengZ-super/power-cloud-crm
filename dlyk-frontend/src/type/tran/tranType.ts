/**
 * 交易管理
 */
export interface ITran {
    /**
     * 主键
     */
    id?: number;

    /**
     * 交易流水号
     */
    tranNo?: string;

    /**
     * 客户ID
     */
    customer?: string;

    /**
     * 交易金额
     */
    money?: number; // or string if you prefer to handle BigDecimal as string

    /**
     * 预计成交日期
     */
    expectedDate?: Date | string; // string if parsing from JSON

    /**
     * 交易所处阶段
     */
    stage?: string;

    /**
     * 交易描述
     */
    description?: string;

    /**
     * 下次联系时间
     */
    nextContactTime?: Date | string; // string if parsing from JSON

    /**
     * 创建时间
     */
    createTime?: Date | string; // string if parsing from JSON

    /**
     * 创建人
     */
    createBy?: string;

    /**
     * 编辑时间
     */
    editTime?: Date | string; // string if parsing from JSON

    /**
     * 编辑人
     */
    editBy?: string;
}