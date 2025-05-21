import request from "@/utils/request.ts";

/**
 * 获取概览数据
 */
export async function getStatisticSummary() {
    try {
        return await request.get(`/statistic/summary`, {});
    } catch (e) {
        console.error(e);
    }
}