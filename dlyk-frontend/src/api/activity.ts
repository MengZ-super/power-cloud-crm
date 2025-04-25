import request from "@/utils/request.ts";

/**
 * 活动列表分页查询
 * @param page
 * @param pageSize
 */
export async function getActivityList(page: number, pageSize: number) {
    const params = new URLSearchParams();
    params.append('page', page.toString());
    params.append('pageSize', pageSize.toString());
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