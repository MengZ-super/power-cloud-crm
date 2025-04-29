export interface ActivityRemark {
    /**
     * 主键，自动增长，活动备注ID
     */
    id: number;

    /**
     * 活动ID
     */
    activityId: number;

    /**
     * 备注内容
     */
    noteContent: string;

    /**
     * 备注编辑时间
     */
    editTime: Date;

    /**
     * 备注编辑人
     */
    editUser: '',
    /**
     * 备注创建人
     */
    createUser:''

}