import request from "@/utils/request.ts";
import type {Clue} from "@/type/clue/clueType.ts";
import type {ClueToCustomer} from "@/type/clue/clueToCustomerType.ts";

/**
 * 线索管理分页查询
 *
 * @return
 */
export async function getClueList(page: number, pageSize: number) {
    try {
        return request.get('/clue', {params: {page, pageSize}})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 线索Excel导入(文件上传)
 * @param formData
 */
export async function uploadClue(formData: FormData) {
    try {
        return request.post('/clue/upload', formData)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据字典类型编码获取字典值 比如 根据 intentionState获取意向状态：无意向，有意向，意向不明
 * @param typeCode
 */
export async function getDicValueByTypeCode(typeCode: string) {
    try {
        return request.get(`/dicValue/${typeCode}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 获取意向产品
 */
export async function getProductOps() {
    try {
        return request.get('/product/nameOptions')
    } catch (e) {
        console.log(e)
    }
}

/**
 * 手机好是否已经录入过
 * @param phone
 */
export async function phoneExist(phone: string) {
    try {
        return request.get('/clue/phone', {params: {phone}})
    } catch (e) {
        console.log(e)
    }
}

/**
 * 录入线索（新增）
 * @param clueAddForm
 */
export async function addClue(clueAddForm: Clue) {
    try {
        return request.post('/clue', clueAddForm)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据线索Id查询详情
 * @param id
 */
export async function getClueById(id: number) {
    try {
        return await request.get(`/clue/${id}`)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 线索转换为客户
 * @param clueId
 * @param customerTraceForm
 */
export async function transToCustomer(customerTraceForm: ClueToCustomer) {
    try {
        return await request.post('/clue/transToCustomer', customerTraceForm)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 根据Id删除线索
 * @param id
 */
export async function deleteClue(id: number) {
    try {
        return await request.delete(`/clue/${id}`)
    } catch (e) {
        console.log(e)
    }
}