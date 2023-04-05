package com.mok.scaffold.common;

public interface Constant {

    Long ADMIN_ROLE_ID = 1L;

    /** 日期时间格式化 */
    String FMT_YMD_HMS = "yyyy-MM-dd HH:mm:ss";

    /** 日期格式化 */
    String FMT_YMD = "yyyy-MM-dd";

    /** 时间格式化 */
    String FMT_HMS = "HH:mm:ss";

    /** API接口前缀 */
    String API_PREFIX = "sys/";

    /** JPA统一软删除查询条件 */
    String JPA_WHERE_CLAUSE = " deleted = 0 ";

    /** Redis key generator */
    String REDIS_KEY_GENERATOR = "redisKey";

    /** 超级管理员 */
    String SUPER_ADMIN = "administrator";

    /** DEV 环境 */
    String ENV_DEV = "dev";

    /** PROD 环境 */
    String ENV_PROD = "prod";
}
