/**
 * 字典类型的接口
 */
export interface DicType {
    /**
     * 主键，自动增长，字典类型ID
     */
    id: number;

    /**
     * 字典类型代码
     */
    typeCode: string;

    /**
     * 字典类型名称
     */
    typeName: string;

    /**
     * 备注
     */
    remark: string;
}

/**
 * 字典值的接口
 */
export interface DicValue {
    /**
     * 主键，自动增长，字典类型ID
     */
    id: number;

    /**
     * 字典类型代码
     */
    typeCode: string;

    /**
     * 字典类型名称
     */
    typeValue: string;

    /**
     * 备注
     */
    order: string;

    /**
     * 备注
     */
    remark:string
}