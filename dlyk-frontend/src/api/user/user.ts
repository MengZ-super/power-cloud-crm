// user.ts

// 带类型提示的请求
import request from "@/utils/request.ts";
import type {IPassword} from "@/type/user/userType.ts";

/**
 * 免登录接口
 */
export async function freeLogin() {
    try {
        return await request.get(`/user/freeLogin`, {});
    } catch (e) {
        console.error(e);
    }
}

/**
 * 登录接口
 * @param data
 */
export async function userLogin(data: any) {
    let params = new URLSearchParams();
    params.append("loginAct", data.loginAct)
    params.append("loginPwd", data.loginPwd)
    params.append("rememberMe", data.rememberMe)
    try {
        // 将返回response.data
        return await request.post('/login', params, {
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            }
        });
    } catch (e) {
        console.error(e);
    }
}

/**
 * 获取登录用户信息
 */
export async function getUserInfo() {
    try {
        return await request.get(`/user/info`, {});
    } catch (err) {
        console.error(err);
    }
}

/**
 * 登出
 */
export async function userLogout() {
    try {
        return await request.get(`/logout`, {});
    } catch (err) {
        console.error(err);
    }
}

/**
 * 分页查询用户列表
 */
export async function getUserList(page: number = 1, pageSize: number = 10,) {
    const params = {
        page,
        pageSize
    }
    try {
        return await request.get('/user/list', {params})
    } catch (e) {
        console.error(e)
    }
}

/**
 * 根据Id查询用户详情
 * @param id
 */
export async function getUserById(id: number) {
    try {
        return await request.get(`/user/${id}`, {});
    } catch (err) {
        console.error(err);
    }
}

/**
 * 新增用户
 * @param data
 */
export async function addUser(data: any) {
    try {
        return await request.post('/user', data)
    } catch (e) {
        console.error(e)
    }
}

/**
 * 修改用户信息
 * @param data
 */
export async function editUser(data: any) {
    try {
        return await request.put('/user', data)
    } catch (e) {
        console.error(e)
    }
}

/**
 * 删除用户
 * @param id
 */
export async function deleteUser(id: number) {
    try {
        return await request.delete(`/user/${id}`, {});
    } catch (err) {
        console.error(err);
    }
}

/**
 * 批量删除用户
 * @param ids
 * @description delete请求是这样定义的 :
 * return service.delete<ApiResponse<T>>(url, config).then((res) => res.data as T); // 强制类型断言
 * 这里为什么要使用 data 因为 ids在这里当做请求体去发送 如果直接传ids会被当成config对象 无法正常处理
 * 所以使用data封装 后在service.delete中会自动处理成请求体
 */
export async function batchDeleteUser(ids: number[]) {
    try {
        return await request.delete(`/user/batchDelete`, {data: ids});
    } catch (err) {
        console.error(err);
    }
}

/**
 * 更新密码
 * @param params
 */
export async function updatePwdFunc(params: IPassword) {
    try {
        return await request.put('/user/pwd', params);
    } catch (err) {
        console.error(err);
    }
}