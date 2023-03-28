package com.mok.scaffold.modules.design.netty2;

import java.io.Serializable;

/**
 * 数据包 @ClassName DataFrame @Description TODO
 *
 * @author wuxiangyi
 * @date 2022年4月8日 上午11:10:46
 */
public class DataFrame implements Serializable {
  /**
   * @Fields serialVersionUID TODO
   */
  private static final long serialVersionUID = 1L;

  // 数据包类型：心跳包
  public static int HEART_PACKAGE = 0;

  // 数据包类型：数据包
  public static int DATA_PACKAGE = 1;

  // 数据包内容：心跳请求
  public static String HEART_BEAT_REQUEST = "ping";

  // 数据包内容：心跳响应
  public static String HEART_BEAT_RESPONSE = "pong";

  // 数据包类型：0-心跳，1-数据包
  private int type;

  // 内容
  private String content;

  public DataFrame(final int type, final String content) {
    this.type = type;
    this.content = content;
  }

  public int getType() {
    return type;
  }

  public void setType(final int type) {
    this.type = type;
  }

  public String getContent() {
    return content;
  }

  public void setContent(final String content) {
    this.content = content;
  }

  @Override
  public String toString() {
    return "DataFrame [type=" + type + ", content=" + content + "]";
  }
}
