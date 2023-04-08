package com.mok.scaffold.modules.sys.api;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

import cn.dev33.satoken.exception.NotLoginException;
import com.mok.scaffold.modules.sys.dto.EditPwdDto;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mok.scaffold.common.R;
import com.mok.scaffold.modules.sys.cache.RoleCache;
import com.mok.scaffold.modules.sys.convert.UserConvert;
import com.mok.scaffold.modules.sys.dto.LoginUserDto;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.UserInfoVo;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static cn.dev33.satoken.exception.NotLoginException.TOKEN_TIMEOUT;
import static cn.dev33.satoken.exception.NotLoginException.TOKEN_TIMEOUT_MESSAGE;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping(value = "/auth")
public class AuthApi {

    private final UserService userService;

    private final UserConvert userConvert;

    @PostMapping("/login")
    @ResponseStatus(code = HttpStatus.OK)
    @ResponseBody
    @SaIgnore
    public Object doLogin(@RequestBody LoginUserDto userDto) {
        final Optional<User> user = userService.findByUserName(userDto.getUsername());

        final String msg = "用户名不存在或密码错误";
        if (!user.isPresent()) {
            return R.error(msg);
        }

        final User u = user.get();
        log.debug("密码:{}", BCrypt.hashpw(userDto.getPassword()));
        if (!BCrypt.checkpw(userDto.getPassword(), u.getPassword())) {
            return R.error(msg);
        }
        StpUtil.login(userDto.getUsername());
        SaTokenInfo token = StpUtil.getTokenInfo();
        if (Objects.nonNull(token)) {
            RoleCache.cacheLoginUserRoles(u);
        }
        return R.success(token);
    }

    @GetMapping("/userinfo")
    @SaCheckLogin
    public R<UserInfoVo> userinfo() {
        final String userName = StpUtil.getLoginIdAsString();
        final Optional<User> user = userService.findByUserName(userName);
        if(user.isPresent()){
            UserInfoVo userInfoVo = userConvert.toInfoVo(user.get());
            userInfoVo.setLoginTime(LocalDateTime.now());
            return R.success(userInfoVo);
        }
        return R.error("未找到用户信息");
    }

    @PostMapping("/update-pwd")
    @SaCheckLogin
    public R<Boolean> updatePwd(@Validated @RequestBody EditPwdDto dto) {
        final Optional<User> user = userService.findByUserName(StpUtil.getLoginIdAsString());
        if(!user.isPresent()){
            throw new NotLoginException(TOKEN_TIMEOUT_MESSAGE, this.getClass().getSimpleName(), TOKEN_TIMEOUT);
        }

        User u = user.get();
        if (!BCrypt.checkpw(dto.getOldPassword(), u.getPassword())) {
            return R.error("旧密码错误，请重试");
        }
        u.setPassword(dto.getNewPassword());
        return R.success(userService.updatePwd(u));
    }

    @PostMapping("/logout")
    @SaCheckLogin
    public R<Boolean> logout() {
        RoleCache.clearLoginUserRoles(StpUtil.getLoginId(""));
        StpUtil.logout();
        return R.success();
    }
}
