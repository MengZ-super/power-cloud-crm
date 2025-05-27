import request from "@/utils/request.ts";
/**
 * 分页查询
 * @param page
 * @param pageSize
 */
export async function getSystemInfoList(page: number, pageSize: number){
    try {
        return request.get('/system',{params:{page,pageSize}})
    } catch (e) {
        console.log(e)
    }
}