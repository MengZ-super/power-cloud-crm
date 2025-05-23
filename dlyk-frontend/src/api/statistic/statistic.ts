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

/**
 * 获取销售漏斗图数据
 */
export async function getSaleFunnelData() {
    try {
        return await request.get(`/statistic/saleFunnelData`, {});
    } catch (e) {
        console.error(e);
    }
}

/**
 * 获取线索来源饼状图数据
 */
export async function getClueSourcePieData() {
    try {
        return await request.get(`/statistic/clueSourcePieData`, {});
    } catch (e) {
        console.error(e);
    }
}

/**
 * 获取市场活动柱状图数据
 */
export async function getMarketActivityBarData() {
    try {
        return await request.get(`/statistic/marketActivityBarData`, {});
    } catch (e) {
        console.error(e);
    }
}
/**
 * 获取某年某月的所有天数线索数据折线图
 */
export async function getClueLineChartData(yearMonth:string) {
    const params = new URLSearchParams();
    params.append('yearMonth', yearMonth)
    try {
        return await request.get(`/statistic/clueLineChartData`, {params});
    } catch (e) {
        console.error(e);
    }
}
/**
 * 获取客户数据柱状图
 */
export async function getCustomerBarChartData() {
    try {
        return await request.get(`/statistic/customerBarChartData`, {});
    } catch (e) {
        console.error(e);
    }
}
/**
 * 获取交易数据条形图图
 */
export async function getTranBarChartData() {
    try {
        return await request.get(`/statistic/tranBarChartData`, {});
    } catch (e) {
        console.error(e);
    }
}