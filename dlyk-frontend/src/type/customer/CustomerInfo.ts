export interface CustomerInfo {
    /**
     * 主键
     */
    id: number

    /**
     * 线索ID
     */
    clueId: number;

    /**
     * 选购产品
     */
    product: string;

    /**
     * 客户描述
     */
    description: string;

    /**
     * 下次联系时间
     */
    nextContactTime: Date;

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