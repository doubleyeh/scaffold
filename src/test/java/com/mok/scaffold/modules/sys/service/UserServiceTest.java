package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.security.LoginUser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserServiceTest {

  @Autowired private UserService userService;

  @Test
  void testLoadByUserName() {
    Optional<LoginUser> opt = userService.loadByUserName("admin");
    Assertions.assertTrue(opt.isPresent());
  }
}
