// 角色列表分页查询
import request from "@/utils/request.ts";

export async function getPermissionTree() {
    try {
        return request.get('/permission/tree',{})
    } catch (e) {
        console.log(e)
    }
}