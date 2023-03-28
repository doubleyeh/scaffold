package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.modules.sys.entity.Role;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RoleServiceTest {

  @Autowired private RoleService roleService;

  @Test
  @Order(1)
  void testAdd() {
    Role role = new Role();
    role.setRoleName("Test");
    role.setDisabled(false);
    role.setDeleted(0);

    roleService.add(role);

    Assertions.assertNotNull(role.getId());
  }

  @Test
  @Order(2)
  void testDeleteLogic() {
    Role role = roleService.queryAll().get(0);

    Assertions.assertTrue(roleService.delete(role));
  }

  @Test
  @Order(100)
  void testDelete() {
    Assertions.assertTrue(roleService.realDeleteAll());
  }
}
