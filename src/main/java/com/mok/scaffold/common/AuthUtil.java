package com.mok.scaffold.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

@Data
@Component
@AllArgsConstructor
public class AuthUtil {

  private final JwtProperties properties;
  private final Environment env;

  private static final String ISS = "satan";

  private static final String AUTHORITY_CLAIMS = "authority";

  /**
   * 创建token
   *
   * @param username 用户名
   * @return Token
   */
  public String generateToken(String username) {
    System.out.println(System.currentTimeMillis());
    return Jwts.builder()
        .signWith(SignatureAlgorithm.HS512, this.properties.getSecret())
        .setIssuer(ISS)
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + getExpiredSecond() * 1000))
        .compact();
  }

  // 从token中获取用户名
  public String getUsername(String token) {
    return getTokenBody(token).getSubject();
  }

  // 是否已过期
  public boolean isExpiration(String token) {
    try {
      return getTokenBody(token).getExpiration().before(new Date());
    } catch (ExpiredJwtException e) {
      return true;
    }
  }

  private Claims getTokenBody(String token) {
    return Jwts.parser().setSigningKey(this.properties.getSecret()).parseClaimsJws(token).getBody();
  }

  /**
   * 秒
   *
   * @return 过期时间
   */
  public long getExpiredSecond() {
    return this.properties.getExpired() * 60;
  }

  public String getUsername(HttpServletRequest request) {
    String tokenHeader = request.getHeader(getProperties().getHeader());
    return getUsername(tokenHeader.replace(getProperties().getPrefix(), ""));
  }
}
