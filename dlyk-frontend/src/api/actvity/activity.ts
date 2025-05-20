import request from "@/utils/request.ts";
import type {Activity, SearchActivity} from "@/type/activity/activityType.ts";

/**
 * 活动列表分页查询
 * @param page
 * @param pageSize
 * @param conditions
 * @description undefined在这里是一个值的意思 意思是变量已经被声明但是没有赋值
 */
export async function getActivityList(page: number, pageSize: number, conditions?: Partial<SearchActivity>) {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('pageSize', pageSize.toString());
    /**
     * 条件查询
     */
    if (conditions) {
        Object.entries(conditions).forEach(([key, value]) => {
            if (value !== undefined && value !== null) {
                params.append(key, value.toString())
            }
        })
    }
    try {
        return await request.get('/activity', {params})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 获取负责人列表
 */
export async function getActivityOwnerList() {
    try {
        return await request.get('/activity/owner')
    } catch (e) {
        console.log(e)
    }
}

/**
 * 录入市场活动
 * @param activityForm
 */
export async function addActivity(activityForm: Partial<Activity>) {
    try {
        return await request.post('/activity', activityForm)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 编辑市场活动
 * @param activityForm
 */
export async function editActivity(activityForm: Partial<Activity>) {
    try {
        return await request.put('/activity', activityForm)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据id查询市场活动
 * @param id
 */
export async function getActivityById(id: number) {
    try {
        return await request.get(`/activity/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 批量删除市场活动
 * @param ids
 * @description delete请求是这样定义的 :
 * return service.delete<ApiResponse<T>>(url, config).then((res) => res.data as T); // 强制类型断言
 * 这里为什么要使用 data 因为 ids在这里当做请求体去发送 如果直接传ids会被当成config对象 无法正常处理
 * 所以使用data封装 后在service.delete中会自动处理成请求体
 */
export async function deleteBatchActivity(ids: number[]) {
    try {
        return await request.delete('/activity/batch', {data: ids})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据活动ID删除活动
 * @param id
 */
export async function deleteActivity(id: number) {
    try {
        return await request.delete(`/activity/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 获取活动名称下拉框选型
 * @param id
 */
export async function getActivityNameOps() {
    try {
        return await request.get('/activity/nameOptions')
    } catch (e) {
        console.log(e)
    }
}