/**
 * 产品接口
 */
export interface IProduct {
    /**
     * 主键，自动增长，线索ID
     */
    id?: number;

    /**
     * 产品名称
     */
    name?: string;

    /**
     * 官方指导起始价
     */
    guidePriceS?: number; // 或 string 如果需要更高精度

    /**
     * 官方指导最高价
     */
    guidePriceE?: number; // 或 string 如果需要更高精度

    /**
     * 经销商报价
     */
    quotation?: number; // 或 string 如果需要更高精度

    /**
     * 状态 0在售 1售罄
     */
    state?: 0 | 1; // 使用联合类型明确状态值
}