import request from "@/utils/request.ts";
import type {SearchActivity} from "@/type/activityType.ts";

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