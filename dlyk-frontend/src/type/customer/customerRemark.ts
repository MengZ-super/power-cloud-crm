/**
 * 客户备注信息接口
 */
export interface ICustomerRemark {
    /**
     * 主键，自动增长，客户备注ID
     */
    id?: number;

    /**
     * 客户ID
     */
    customerId: number;

    /**
     * 跟踪方式
     */
    noteWay: string;

    /**
     * 跟踪内容
     */
    noteContent: string;

    /**
     * 跟踪人ID
     */
    createBy: number;

    /**
     * 跟踪时间
     */
    createTime: Date | string;

    /**
     * 编辑时间
     */
    editTime?: Date | string;

    /**
     * 编辑人ID
     */
    editBy?: number;
}

/**
 * 新增或修改客户备注信息
 */
export interface CustomerRemarkAddOrUpdateDTO {
    /**
     * 主键，自动增长，客户备注ID
     */
    id?: number;

    /**
     * 客户ID
     */
    customerId?: number;
    /**
     * 跟踪方式
     */
    noteWay?: string;
    /**
     * 跟踪方式id
     */
    noteWayId?: number;

    /**
     * 跟踪内容
     */
    noteContent?: string;

}
