package com.mok.scaffold.modules.sys.api;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.mok.scaffold.common.Response;
import com.mok.scaffold.modules.sys.dto.LoginUserDto;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.UserService;
import lombok.AllArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping(value = "/auth")
public class AuthApi {

  private final UserService userService;

  @PostMapping("login")
  public Response<SaTokenInfo> doLogin(@RequestBody LoginUserDto userDto) {
    Optional<User> user = userService.findByUserName(userDto.getUsername());

    String msg = "用户名不存在或密码错误";
    if (user.isEmpty()) {
      return Response.error(msg);
    }

    User u = user.get();
    if (!BCrypt.checkpw(userDto.getPassword(), u.getPassword())) {
      return Response.error(msg);
    }
    StpUtil.login(u.getUserName());

    return Response.success(StpUtil.getTokenInfo());
  }

  @PostMapping("logout")
  public Response<Boolean> logout() {
    StpUtil.logout();
    return Response.success();
  }
}
