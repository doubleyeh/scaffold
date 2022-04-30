package com.mok.scaffold.modules.sys.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.modules.sys.entity.Role;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RoleApiTest {
  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Test
  @Order(1)
  void testAdd() throws Exception {
    Role role = new Role().setRoleName("Admin").setDisabled(false);
    mockMvc
        .perform(
            post("/sys/role")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(role))
                .with(SecurityMockMvcRequestPostProcessors.user("admin")))
        .andExpect(status().isOk())
        .andDo(print());
  }

  @Test
  @Order(2)
  void testSearch() throws Exception {
    mockMvc
        .perform(
            get("/sys/role")
                .param("roleName", "a")
                .param("page", "0")
                .param("size", "10")
                .with(SecurityMockMvcRequestPostProcessors.user("admin")))
        .andExpect(status().isOk())
        .andDo(print());
  }
}
