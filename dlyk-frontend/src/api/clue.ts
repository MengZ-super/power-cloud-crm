import request from "@/utils/request.ts";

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