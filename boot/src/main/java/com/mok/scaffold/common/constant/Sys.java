package com.mok.scaffold.common.constant;

public interface Sys {

    Long ADMIN_ROLE_ID = 1L;

    /** API接口前缀 */
    String API_PREFIX = "sys/";

    /** JPA统一软删除查询条件 */
    String JPA_WHERE_CLAUSE = " deleted = 0 ";

}
