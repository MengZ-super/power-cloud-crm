import request from "@/utils/request.ts";
import type {IProduct} from "@/type/product/productType.ts";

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

/**
 * 新增产品
 * @param param
 */
export async function saveProductData(param: IProduct) {
    try {
        return await request.post('/product', param)
    } catch (e) {
        console.log(e)
    }
}


/**
 * 根据Id查询单个产品
 * @param id
 */
export async function selectProductById(id: number) {
    try {
        return await request.get(`/product/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 单个删除产品
 * @param id
 */
export async function deleteById(id: number) {
    try {
        return await request.delete(`/product/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 更新产品
 * @param param
 */
export async function updateProductData(param: IProduct) {
    try {
        return await request.put('/product', param)
    } catch (e) {
        console.log(e)
    }
}