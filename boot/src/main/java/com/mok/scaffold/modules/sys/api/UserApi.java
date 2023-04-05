package com.mok.scaffold.modules.sys.api;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.R;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.service.UserService;
import com.mok.scaffold.modules.sys.vo.UserVo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "user")
public class UserApi {

    private final UserService userService;

    @PostMapping
    public R<User> add(@RequestBody @Validated final User user) {
        return R.success(userService.addUser(user));
    }

    @GetMapping
    public R<Page<UserVo>> search(@QuerydslPredicate(root = User.class) Predicate predicate, final Pageable pageable) {
        if (predicate == null)
            predicate = new BooleanBuilder();
        final Page<UserVo> page = userService.selectPage(predicate, pageable);
        return R.success(page);
    }

    @GetMapping("/{id}")
    public R<User> detail(@PathVariable final Long id) {
        final Optional<User> opt = userService.get(id);
        if (!opt.isPresent()) {
            return R.error("未找到信息");
        }
        User user = opt.get();
        user.setPassword("");
        return R.success(user);
    }

    @PutMapping
    public R<User> update(@RequestBody @Validated final User user) {
        User updateUser = userService.updateUser(user);
        updateUser.setPassword("");
        return R.success(updateUser);
    }

    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable final Long id) {
        if (userService.deleteById(id)) {
            return R.success(true);
        }
        return R.error("删除失败");
    }
}
