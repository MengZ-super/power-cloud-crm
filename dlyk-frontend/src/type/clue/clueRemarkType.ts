/**
 * 线索备注类型
 */
export interface ClueRemark {
    /**
     * 主键，自动增长，线索备注ID
     */
    id: number;

    /**
     * 线索ID
     */
    clueId: number;

    /**
     * 跟踪方式
     */
    noteWay: string;

    /**
     * 跟踪内容
     */
    noteContent: string;

    /**
     * 跟踪时间
     */
    createTime: Date;

    /**
     * 跟踪人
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

    /**
     * 删除状态（0正常，1删除）
     */
    deleted: number;
}