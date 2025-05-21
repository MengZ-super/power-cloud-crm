import request from "@/utils/request.ts";

/**
 * 客户；；列表分页查询
 * @param page
 * @param pageSize
 */
export async function getCustomerList(page: number, pageSize: number) {
    const urlSearchParams = new URLSearchParams();
    urlSearchParams.append('page', String(page))
    urlSearchParams.append('pageSize', String(pageSize))
    try {
        return request.get('/customer', {params: urlSearchParams})
    } catch (e) {
        console.log(e)
    }
}