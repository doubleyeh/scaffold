package com.mok.scaffold.common;

public final class JpaDslUtil {

  /**
   * 字符串参数增加 左右百分号(%)
   *
   * @param str 值
   */
  public static final String addLikePercent(String str) {
    return "%" + str + "%";
  }
}
