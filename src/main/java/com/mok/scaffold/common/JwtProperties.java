package com.mok.scaffold.common;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Accessors(chain = true)
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

  /** 密钥 */
  private String secret;

  /** 过期时间 分钟 */
  private long expired;

  /** token 前缀 */
  private String prefix;

  /** 请求头 */
  private String header;
}
