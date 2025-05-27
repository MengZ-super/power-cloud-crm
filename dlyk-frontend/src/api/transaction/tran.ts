import request from "@/utils/request.ts";

// =============交易管理===============

/**
 * 分页查询
 */
export async function getTranDataListByPage(page: number, pageSize: number) {
    try {
        return await request.get('/tran',{params: {page, pageSize}})
    } catch (e) {
        console.log(e)
    }
}