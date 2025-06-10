import type {CustomerInfo} from "@/type/customer/CustomerInfo.ts";
import type {Clue} from "@/type/clue/clueType.ts";

/**
 * 客户Excel数据接口
 */
export interface CustomerExcel {

    /** 主键 */
    id: number
    /** 所属人 */
    owner: string;

    /** 所属活动 */
    activity: string;

    /** 客户姓名 */
    fullName: string;

    /** 客户称呼 */
    appellation: string;

    /** 客户手机 */
    phone: string;

    /** 客户微信 */
    weixin: string;

    /** 客户QQ */
    qq: string;

    /** 客户邮箱 */
    email: string;

    /** 客户年龄 */
    age: number;

    /** 客户职业 */
    job: string;

    /** 客户年收入 */
    yearIncome: number;

    /** 客户住址 */
    address: string;

    /** 是否贷款 */
    needLoan: string;

    /** 客户产品 */
    product: string;

    /** 客户来源 */
    source: string;

    /** 客户描述 */
    description: string;

    /** 下次联系时间 */
    nextContactTime: Date | string;

    customer:CustomerInfo

    clue:Clue;
}