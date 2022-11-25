package com.mok.scaffold.modules.sys.api;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.StpUtil;
import com.mok.scaffold.common.Response;
import com.mok.scaffold.modules.sys.dto.LoginUserDto;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.UserService;
import lombok.AllArgsConstructor;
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
  public Response<String> doLogin(@RequestBody LoginUserDto userDto) {
    Optional<User> user = userService.findByUserName(userDto.getUsername());

    String msg = "用户名不存在或密码错误";
    if(!user.isPresent()){
      return Response.error(msg);
    }

    User u = user.get();
    String pwd = BCrypt.hashpw(userDto.getPassword(), u.getSlat());
    if(!BCrypt.checkpw(u.getPassword(), pwd)){
      return Response.error(msg);
    }
    StpUtil.login(u.getUserName());

    return Response.success(StpUtil.getTokenValue());
  }
}
