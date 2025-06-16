package com.kurise.dlyk.constants;

import com.kurise.dlyk.pojo.TActivity;

import java.util.List;

/**
 * 常量类
 */
public class Constants {

    public static final String LOGIN_URI = "/login";

    public static final String LOGOUT_URI = "/logout";

    // redis的key的命名规范： 项目名:模块名:功能名:唯一业务参数(比如用户id)
    public static final String REDIS_JWT_KEY = "dlyk:user:login:";

    // redis中负责人的key
    public static final String REDIS_OWNER_KEY = "dlyk:user:owner";

    public static final String REDIS_ACTIVITY_KEY = "activity:list";

    // jwt过期时间7天
    public static final Long EXPIRE_TIME = 7 * 24 * 60 * 60L;

    // jwt过期时间30分钟
    public static final Long DEFAULT_EXPIRE_TIME = 30 * 60L;

    // 分页时每页显示10条数据
    public static final int PAGE_SIZE = 10;

    // 请求token的名称
    public static final String TOKEN_NAME = "Authorization";

    public static final String EMPTY = "";

    // 导出Excel的接口路径
    public static final String EXPORT_EXCEL_URI = "customer/exportExcel";

    public static final String EXCEL_FILE_NAME = "客户信息数据";

    public static final long OWNER_CACHE_HOURS = 7 * 24 * 60 * 60L;

    // 导出Excel的文件名称
    public static final String CUSTOMER_INFORMATION_DATA = "客户信息数据";

    // 销售漏斗图数据统计
    public static final String CLUE = "线索";
    public static final String CUSTOMER = "客户";
    public static final String DEAL = "成交";
    public static final String TRANSACTION = "交易";
    public static final String KNIFE4J = "/doc.html/**";
    public static final String API_DOCS = "/v3/api-docs/**";
    public static final String WEBJARS = " /webjars/**";

 }
