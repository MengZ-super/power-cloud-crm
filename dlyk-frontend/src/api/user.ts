// user.ts

// 带类型提示的请求
import request from "@/utils/request.ts";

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
 * 获取登录用户信息接口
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
        console.group('data', data)
        return await request.post('/user', data)
    } catch (e) {
        console.error(e)
    }
}

/**
 * 编辑用户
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
 */
export async function batchDeleteUser(ids: number[]) {
    try {
        return await request.delete(`/user/batchDelete`, {data: ids});
    } catch (err) {
        console.error(err);
    }
}