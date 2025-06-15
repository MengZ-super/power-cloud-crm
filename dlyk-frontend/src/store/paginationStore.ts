import {defineStore} from "pinia";
import type {Pagination} from "@/type/pageType.ts";

/**
 * 存储分页信息
 */
export const usePaginationStore = defineStore('pagination', () => {
    const pagination = ref<Pagination>({
        page: 1,
        pageSize: 10,
        total: 0
    })
    /**
     * 设置页码值
     * @param newPagination
     */
    const setPage = (newPagination: number) => {
        pagination.value.page = newPagination
    }
    /**
     * 获取当前页码值
     */
    const getPage = () => {
        return pagination.value.page
    }
    /**
     * 重置分页信息
     */
    const resetPagination = () => {
        pagination.value = {
            page: 1,
            pageSize: 10,
            total: 0
        }
    }
    return {pagination, setPage, getPage, resetPagination}
})