/**
 * 线索详情类型
 */
export interface ClueDetails {
    /**
     * 主键，自动增长，线索ID
     */
    id: number;

    /**
     * 线索所属人ID
     */
    owner: string;

    /**
     * 活动ID
     */
    activity: string;

    /**
     * 姓名
     */
    fullName: string;

    /**
     * 称呼
     */
    appellation: string;

    /**
     * 手机号
     */
    phone: string;

    /**
     * 微信号
     */
    weixin: string;

    /**
     * QQ号
     */
    qq: string;

    /**
     * 邮箱
     */
    email: string;

    /**
     * 年龄
     */
    age: number;

    /**
     * 职业
     */
    job: string;

    /**
     * 年收入
     */
    yearIncome: number;

    /**
     * 地址
     */
    address: string;
    /**
     * 是否需要贷款（0不需要，1需要）
     */
    needLoan: string;

    /**
     * 意向状态
     */
    intentionState: string;

    /**
     * 意向产品
     */
    intentionProduct: string;

    /**
     * 线索状态
     */
    state: string;

    /**
     * 线索来源
     */
    source: string;

    /**
     * 线索描述
     */
    description: string;

    /**
     * 下次联系时间
     */
    nextContactTime: string;

    /**
     * 创建时间
     */
    createTime: Date;

    /**
     * 创建人
     */
    createBy: string;

    /**
     * 编辑时间
     */
    editTime: Date;

    /**
     * 编辑人
     */
    editBy: string;

}