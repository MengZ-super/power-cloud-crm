import request from "@/utils/request.ts";

/**
 * 分页查询
 * @param page
 * @param pageSize
 */
export async function getProductDataListByPage(page: number, pageSize: number) {
    try {
        return await request.get('/product', {params: {page, pageSize}})
    } catch (e) {
        console.log(e)
    }
}