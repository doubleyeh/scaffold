package com.mok.scaffold.modules.sys.service;

import cn.dev33.satoken.secure.BCrypt;
import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.UserConvert;
import com.mok.scaffold.modules.sys.dto.UserQueryDto;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.repository.UserRepository;
import com.mok.scaffold.modules.sys.vo.UserVo;
import lombok.AllArgsConstructor;
import org.apache.logging.log4j.util.Strings;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
@CacheConfig(cacheNames = {"users"})
public class UserServiceImpl extends CurdServiceImpl<User, Long, UserRepository> implements UserService {

    private final UserRepository userRepository;

    private final RoleService roleService;

    private final UserConvert userConvert;

    @Override
    @Cacheable(key = "#dto")
    public Page<UserVo> selectPage(UserQueryDto dto, Pageable pageable) {

        Page<User> page = selectPage(User.getTableName(), User.class, this.toMap(dto), pageable);
        List<UserVo> voList = userConvert.toVoList(page.getContent());

        return new PageImpl<>(voList, pageable, page.getTotalElements());
    }

    /**
     * 根据用户名查找用户信息
     *
     * @param userName 用户名
     * @return 用户
     */
    @Override
    public Optional<User> findByUsername(@NonNull final String userName) {
        Optional<User> opt = userRepository.findByUsernameEquals(userName);
        if(opt.isEmpty()){
            return opt;
        }

        opt.get().setRoles(roleService.findRoleByUserId(opt.get().getId()));
        return opt;
    }

    /**
     * 根据手机号查找用户信息
     *
     * @param phone 手机号
     * @return 用户
     */
    @Override
    public Optional<User> findByPhone(@NonNull final String phone) {
        return userRepository.findByPhoneEquals(phone);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User addUser(User user) {
        Optional<User> exists = findByUsername(user.getUsername());
        if (exists.isPresent()) {
            throw new RuntimeException("用户名[" + user.getUsername() + "]已存在");
        }

        if (!CollectionUtils.isEmpty(user.getRoles())) {
            Iterable<Role> roleList = roleService
                    .findAllById(user.getRoles().stream().map(Role::getId).collect(Collectors.toList()));
            user.setRoles(StreamSupport.stream(roleList.spliterator(), false).collect(Collectors.toSet()));
        }

        user.setPassword(BCrypt.hashpw(user.getPassword()));
        return saveOrUpdate(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User updateUser(User user) {
        User old = get(user.getId()).orElse(null);
        if (Objects.isNull(old)) {
            throw new RuntimeException("用户不存在");
        }
        if (Strings.isNotBlank(user.getPassword())) {
            old.setPassword(BCrypt.hashpw(user.getPassword()));
        }
        old.setPhone(user.getPhone());
        old.setGender(user.getGender());
        old.setState(user.getState());
        old.setNickName(user.getNickName());
        old.setDeptId(user.getDeptId());
        old.setRoles(user.getRoles());
        old.setUserType(user.getUserType());

        if (!CollectionUtils.isEmpty(user.getRoles())) {
            Iterable<Role> roleList = roleService
                    .findAllById(user.getRoles().stream().map(Role::getId).collect(Collectors.toList()));
            old.setRoles(StreamSupport.stream(roleList.spliterator(), false).collect(Collectors.toSet()));
        }

        return update(old);
    }

    @Override
    public Boolean updatePwd(User user) {
        user.setPassword(BCrypt.hashpw(user.getPassword()));
        saveOrUpdate(user);
        return true;
    }
}
