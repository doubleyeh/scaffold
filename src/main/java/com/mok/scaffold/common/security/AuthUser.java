package com.mok.scaffold.common.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.mok.scaffold.common.Constant;
import com.mok.scaffold.modules.sys.entity.Role;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Data
@Accessors(chain = true)
@ToString
public class AuthUser implements UserDetails, CredentialsContainer, Serializable {

  private LoginUser userInfo;

  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @DateTimeFormat(pattern = Constant.FMT_YMD_HMS)
  @JsonFormat(pattern = Constant.FMT_YMD_HMS)
  private LocalDateTime loginTime;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    final List<Role> roles = userInfo.getRoles();
    final List<GrantedAuthority> authorities = new ArrayList<>();
    for (Role role : roles) {
      List<ScaffoldAuthority> saList =
          role.getAuthorities().stream()
              .map(r -> new ScaffoldAuthority(r.getAuthority()))
              .collect(Collectors.toList());
      authorities.addAll(saList);
    }
    return authorities.stream().distinct().collect(Collectors.toList());
  }

  @Override
  public String getPassword() {
    return userInfo.getPassword();
  }

  @Override
  public String getUsername() {
    return userInfo.getUserName();
  }

  @Override
  public boolean isAccountNonExpired() {
    return Objects.equals(userInfo.getState(), 1);
  }

  @Override
  public boolean isAccountNonLocked() {
    return Objects.equals(userInfo.getState(), 1);
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return Objects.equals(userInfo.getState(), 1);
  }

  @Override
  public boolean isEnabled() {
    return Objects.equals(userInfo.getState(), 1);
  }

  /** 认证完成后，擦除密码 */
  @Override
  public void eraseCredentials() {
    userInfo.setPassword(null);
  }
}
