export interface Activity {
    /**
     * 主键，自动增长，活动ID
     */
    id: number;

    /**
     * 活动负责人名称
     */
    owner: string;

    /**
     * 活动负责人ID
     */
    ownerId: number;
    /**
     * 活动名称
     */
    name: string;

    /**
     * 活动开始时间
     */
    startTime: Date;

    /**
     * 活动结束时间
     */
    endTime: Date;

    /**
     * 活动预算
     */
    cost: number;

    /**
     * 活动描述
     */
    description: string;

    /**
     * 活动创建时间
     */
    createTime: Date;

    /**
     * 活动创建人
     */
    createActivityUser: string;

    /**
     * 活动编辑时间
     */
    editTime: Date;

    /**
     * 活动编辑人
     */
    editActivityUser: string;

}

/**
 * 活动条件查询
 */
export interface SearchActivity {
    /**
     * 活动负责人
     */
    owner: string
    /**
     * 活动名称
     */
    name: string;

    /**
     * 活动开始时间
     */
    startTime: Date;

    /**
     * 活动结束时间
     */
    endTime: Date;

    /**
     * 活动预算
     */
    cost: number;

    /**
     * 活动创建时间
     */
    createTime: Date;

}