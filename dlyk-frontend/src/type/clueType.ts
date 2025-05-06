/**
 * 线索表接口
 */
export interface Clue {
    /**
     * 主键，自动增长，线索ID
     */
    id?: number;

    /**
     * 线索所属人ID
     */
    ownerId?: number;
    /**
     * 线索负责人
     */
    owner?: string;

    /**
     * 活动名称
     */
    activityName?: string;
    /**
     * 活动ID
     */
    activityId?: number;

    /**
     * 姓名
     */
    fullName?: string;

    /**
     * 称呼id
     */
    appellation?: number;

    /**
     * 称呼名称
     */
    appellationName?: string

    /**
     * 手机号
     */
    phone?: string;

    /**
     * 微信号
     */
    weixin?: string;

    /**
     * QQ号
     */
    qq?: string;

    /**
     * 邮箱
     */
    email?: string;

    /**
     * 年龄
     */
    age?: number;

    /**
     * 职业
     */
    job?: string;

    /**
     * 年收入
     */
    yearIncome?: number;

    /**
     * 地址
     */
    address?: string;

    /**
     * 是否需要贷款（0不需要，1需要）
     */
    needLoan?: 0 | 1;

    needLoanName?: string;
    /**
     * 意向状态
     */
    intentionState?: number;

    /**
     * 意向状态名称
     */
    intentionStateName?: string
    /**
     * 意向产品id
     */
    intentionProduct?: number;
    /**
     * 意向产品名称
     */
    intentionProductName?: string;

    /**
     * 线索状态
     */
    state?: number;

    /**
     * 线索状态名称
     */
    stateName?: string

    /**
     * 线索来源
     */
    source?: number;

    sourceName?: string

    /**
     * 线索描述
     */
    description?: string;

    /**
     * 下次联系时间
     */
    nextContactTime?: Date | string;

    /**
     * 创建时间
     */
    createTime?: Date | string;

    /**
     * 创建人
     */
    createBy?: number;

    /**
     * 编辑时间
     */
    editTime?: Date | string;

    /**
     * 编辑人
     */
    editBy?: number;
}