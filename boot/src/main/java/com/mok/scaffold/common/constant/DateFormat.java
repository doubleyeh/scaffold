package com.mok.scaffold.common.constant;

import java.time.format.DateTimeFormatter;

public interface DateFormat {
    /**
     * 日期时间格式化
     */
    String FMT_YMD_HMS = "yyyy-MM-dd HH:mm:ss";

    /**
     * 日期格式化
     */
    String FMT_YMD = "yyyy-MM-dd";

    /**
     * 时间格式化
     */
    String FMT_HMS = "HH:mm:ss";

    DateTimeFormatter DTF_YMD_HMS = DateTimeFormatter.ofPattern(FMT_YMD_HMS);

    DateTimeFormatter DTF_YMD = DateTimeFormatter.ofPattern(FMT_YMD);

    DateTimeFormatter DTF_HMS = DateTimeFormatter.ofPattern(FMT_HMS);
}
