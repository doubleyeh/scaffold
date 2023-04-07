package com.mok.scaffold.common.constant;

public interface Sys {

    String ADMIN_ROLE_ID = "satan";

    /**
     * API接口前缀
     */
    String API_PREFIX = "sys/";

    /**
     * JPA统一软删除查询条件
     */
    String JPA_WHERE_CLAUSE = " deleted = 0 ";

}
