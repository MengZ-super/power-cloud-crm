import request from "@/utils/request.ts";
import type {CustomerRemarkAddOrUpdateDTO} from "@/type/customer/customerRemark.ts";

/*
    传统写法：
    {
      params: {
        page: page,
        pageSize: pageSize
      }
      Es6+简洁写法：当 属性(对应后端的参数)名和变量名(前端发送请求时的传参)相同时，可以省略重复的变量名。
     { params: { page, pageSize } }
}
 */
/**
 * 客户列表分页查询
 * @param customerId
 * @param page
 * @param pageSize
 */
export async function getCustomerRemarkList(customerId: number, page: number, pageSize: number) {
    try {
        return request.get('/customerRemark', {params: {customerId, page, pageSize}})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据Id查询客户备注
 */
export async function getCustomerRemarkById(id: number) {
    try {
        return request.get(`/customerRemark/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 更新客户备注
 */
export async function updateRemark(params: CustomerRemarkAddOrUpdateDTO) {
    try {
        return request.put('/customerRemark', params)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 添加客户备注
 */
export async function addRemark(params: CustomerRemarkAddOrUpdateDTO) {
    try {
        return request.post('/customerRemark', params)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 单个删除客户备注
 */
export async function deleteRemarkById(id: number) {
    try {
        return request.delete(`/customerRemark/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 批量删除客户备注
 */
export async function deleteRemarkBatch(ids: number[]) {
    try {
        return request.delete('/customerRemark', {data: ids})
    } catch (e) {
        console.log(e)
    }
}