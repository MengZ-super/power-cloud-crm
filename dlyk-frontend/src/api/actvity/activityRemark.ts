import type {ActivityRemark} from "@/type/activity/activityRemark.ts";
import request from "@/utils/request.ts";

/**
 * 添加活动备注
 * @param params
 */
export async function addActivityRemark(params: Partial<ActivityRemark>) {
    try {
        return await request.post('/activity/remark', params)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 查询活动备注列表
 * @param page
 * @param pageSize
 * @param activityId
 */
export async function getActivityRemarkList(page: number, pageSize: number, activityId: number) {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('pageSize', pageSize.toString());
    params.append('activityId', activityId.toString());
    try {
        return await request.get('/activity/remark', {params})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据活动备注Id 查询活动备注
 * @param id
 */
export async function getActivityRemarkById(id: number) {
    try {
        return await request.get(`/activity/remark/${id}`)
    } catch (e) {
        console.log(e)
    }
}
/**
 * 根据活动备注Id 更新活动备注
 * @param params
 */
export async function editActivityRemark(params: Partial<ActivityRemark>) {
    try {
        return await request.put('/activity/remark', params)
    } catch (e) {
        console.log(e)
    }
}
/**
 * 根据活动备注Id删除活动备注
 * @param id
 */
export async function deleteActivityRemark(id: number) {
    try {
        return await request.delete(`/activity/remark/${id}`)
    } catch (e) {
        console.log(e)
    }
}