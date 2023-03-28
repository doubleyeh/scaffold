package com.mok.scaffold.modules.sys.api;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.mok.scaffold.common.Response;
import com.mok.scaffold.modules.sys.convert.UserMapper;
import com.mok.scaffold.modules.sys.dto.LoginUserDto;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;
import lombok.AllArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping(value = "/auth")
public class AuthApi {

  private final UserService userService;

  private final UserMapper userMapper;

  @PostMapping("login")
  public Response<SaTokenInfo> doLogin(@RequestBody final LoginUserDto userDto) {
    final Optional<User> user = userService.findByUserName(userDto.getUsername());

    final String msg = "用户名不存在或密码错误";
    if (!user.isPresent()) {
      return Response.error(msg);
    }

    final User u = user.get();
    if (!BCrypt.checkpw(userDto.getPassword(), u.getPassword())) {
      return Response.error(msg);
    }
    StpUtil.login(u.getUserName());

    return Response.success(StpUtil.getTokenInfo());
  }

  @GetMapping("userinfo")
  public Response<UserInfoVo> userinfo() {
    StpUtil.checkLogin();
    final String userName = StpUtil.getLoginIdAsString();
    final Optional<User> user = userService.findByUserName(userName);
    return user.map(value -> Response.success(userMapper.toInfoVo(value)))
        .orElseGet(() -> Response.error("未找到用户信息"));
  }

  @PostMapping("logout")
  public Response<Boolean> logout() {
    StpUtil.logout();
    return Response.success();
  }
}
