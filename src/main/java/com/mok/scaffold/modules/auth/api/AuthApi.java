package com.mok.scaffold.modules.auth.api;

import com.mok.scaffold.common.AuthUtil;
import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.entity.ResultInfo;
import com.mok.scaffold.common.security.LoginUser;
import com.mok.scaffold.modules.auth.entity.MenuVo;
import com.mok.scaffold.modules.sys.convert.MenuConvert;
import com.mok.scaffold.modules.sys.entity.Menu;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.MenuService;
import com.mok.scaffold.modules.sys.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@AllArgsConstructor
@RestController
public class AuthApi {

  private final UserService userService;
  private final AuthUtil authUtil;
  private final MenuConvert menuConvert;
  private final Environment env;
  private final MenuService menuService;

  @GetMapping("/userinfo")
  public ResultInfo userinfo(HttpServletRequest request) {
    LoginUser user = getLoginUser(request);
    if (Objects.isNull(user)) {
      return ResultInfo.fail("用户不存在");
    }

    user.setPassword("");
    user.setRoles(Collections.emptyList());
    return ResultInfo.ok(user);
  }

  @GetMapping("/menus")
  public ResultInfo menus(HttpServletRequest request) {
    LoginUser user = getLoginUser(request);
    if (Objects.isNull(user)) {
      return ResultInfo.fail("用户不存在");
    }

    // 管理员开发环境查看全部
    List<MenuVo> allList = new ArrayList<>();
    if (!Constant.ENV_DEV.equals(env.getActiveProfiles()[0]) && user.isSuperAdmin()) {
      List<Menu> list = menuService.findNotDisabledList();
      allList = list.stream().map(menuConvert::convert).sorted().collect(Collectors.toList());
    } else {
      List<Role> list = user.getRoles();
      for (Role role : list) {
        for (Menu au : role.getAuthorities()) {
          if (!au.getDisabled()) {
            allList.add(menuConvert.convert(au));
          }
        }
      }
      Collections.sort(allList);
    }

    return ResultInfo.ok(turnToTreeList(allList));
  }

  private LoginUser getLoginUser(HttpServletRequest request) {
    String userName = authUtil.getUsername(request);
    Optional<LoginUser> user = userService.loadByUserName(userName);
    return user.orElse(null);
  }

  private List<MenuVo> turnToTreeList(List<MenuVo> list) {
    Map<Long, List<MenuVo>> groupMap =
        list.stream().collect(Collectors.groupingBy(MenuVo::getParentId));
    list.forEach(menu -> menu.setChildren(groupMap.get(menu.getId())));
    return list.stream().filter(menu -> menu.getParentId().equals(0L)).collect(Collectors.toList());
  }
}
