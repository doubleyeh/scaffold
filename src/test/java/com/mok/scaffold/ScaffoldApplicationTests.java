package com.mok.scaffold;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.DigestUtils;

@SpringBootTest
class ScaffoldApplicationTests {

  @Test
  void contextLoads() {}

  @Test
  void testEncryptPwd() {
    String str = DigestUtils.md5DigestAsHex("123456".getBytes());
    System.out.println(str);
    System.out.println(new BCryptPasswordEncoder().encode(str));
  }
}
