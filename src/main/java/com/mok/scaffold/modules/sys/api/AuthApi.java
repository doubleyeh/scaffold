package com.mok.scaffold.modules.sys.api;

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
  public String doLogin(@RequestBody LoginUserDto userDto) {
    Optional<User> user = userService.findByUserName(userDto.getUsername());

    return "";
  }
}
