import request from "@/utils/request.ts";
import type {Role} from "@/type/role/roleType.ts";

// 角色列表分页查询
export async function getRoleList(page: number, pageSize: number) {
    const params = new URLSearchParams();
    params.append('page', String(page))
    params.append('pageSize', String(pageSize))
    try {
        return request.get('/role', {params})
    } catch (e) {
        console.log(e)
    }
}

// 角色新增
export async function addRole(roleData: Role) {
    try {
        return request.post('/role/add', roleData)
    } catch (e) {
        console.log(e)
    }
}



