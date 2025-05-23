import type {ClueRemark} from "@/type/clue/clueRemarkType.ts";
import request from "@/utils/request.ts";

/**
 * 新增线索跟踪内容
 * @param clueRemarkForm
 */
export async function addClueRemark(clueRemarkForm: Partial<ClueRemark>) {
    try {
        return await request.post('/clue/remark', clueRemarkForm)
    } catch (e) {
        console.log(e)
    }
}

/**
 * 线索跟踪分页查询
 * @param clueId
 * @param page
 * @param pageSize
 */
export async function getClueRemarkList(clueId: number, page: number, pageSize: number) {
    const params = new URLSearchParams();
    params.append('clueId', clueId.toString())
    params.append('page', page.toString())
    params.append('pageSize', pageSize.toString())
    try {
        return await request.get('/clue/remark', {params})
    } catch (e) {
        console.log(e)
    }
}