import request from "@/utils/request.ts";

/**
 * 字典类型表分页查询
 * @param page
 * @param pageSize
 */
export async function getDicTypeDataListByPage(page: number, pageSize: number) {
    try {
        return await request.get('/dicType', {params: {page, pageSize}});
    } catch (e) {
        console.log(e);
    }
}

/**
 * 获取所有字典类型表的类型名称
 * @param page
 * @param pageSize
 */
export async function getDicTypeName() {
    try {
        return await request.get('/dicType/typeName', {});
    } catch (e) {
        console.log(e);
    }
}

/**
 * 字典值表分页查询
 * @param page
 * @param pageSize
 */
export async function getDicValueDataListByPage(page: number, pageSize: number) {
    try {
        return await request.get('/dicValue', {params: {page, pageSize}});
    } catch (e) {
        console.log(e);
    }
}

/**
 * 给定字典代码 查询字典值的所有数据+分页
 * @param typeCode
 * @param page
 * @param pageSize
 */
export async function getDicValueByTypeCodePage(typeCode: string, page: number, pageSize: number) {
    const params = new URLSearchParams();
    params.append('typeCode', typeCode)
    params.append('page', String(page))
    params.append('pageSize', String(pageSize))
    try {
        return await request.get('/dicValue/typeCode', {params});
    } catch (e) {
        console.log(e);
    }
}

/**
 * 给定字典代码 查询字典值(不分页)
 */
export async function getDicValueByTypeCode(typeCode: string) {
    try {
        return await request.get(`/dicValue/${typeCode}`);
    } catch (e) {
        console.log(e);
    }
}
