import request from "@/utils/request.ts";
import type {ITran} from "@/type/tran/tranType.ts";



export async function getTranDataListByPage(page: number, pageSize: number) {
    try {
        return await request.get('/tran',{params: {page, pageSize}})
    } catch (e) {
        console.log(e)
    }
}

// 导入交易excel
export async function importTranExcel(formData: FormData) {
    try {
        return request.post('/tran', formData)
    } catch (e) {
        console.log(e)
    }
}

// 根据ID查询交易
export async function getTranById(id: number) {
    try {
        return request.get(`/tran/${id}`)
    } catch (e) {
        console.log(e)
    }
}

// 根据ID查询交易
export async function updateTran(param: ITran) {
    try {
        return request.put('/tran', param)
    } catch (e) {
        console.log(e)
    }
}

// 根据ID单个删除
export async function deleteById(id: number) {
    try {
        return request.delete(`/tran/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**批量删除
 * delete请求是这样定义的 :
 * return service.delete<ApiResponse<T>>(url, config).then((res)
 * => res.data as T); // 强制类型断言 这里为什么要使用 data
 * 因为 ids在这里当做请求体去发送 如果直接传ids会被当成config对象 无法正常处理
 * 所以使用data封装 后在service.delete中会自动处理成请求体
 * @param ids
 */
export async function deleteTranBatch(ids: number[]) {
    try {
        return request.delete('/tran', {data: ids})
    } catch (e) {
        console.log(e)
    }
}