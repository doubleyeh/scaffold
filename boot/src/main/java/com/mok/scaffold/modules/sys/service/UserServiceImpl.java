package com.mok.scaffold.modules.sys.service;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.convert.UserConvert;
import com.mok.scaffold.modules.sys.entity.QUser;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.entity.User;
import com.mok.scaffold.modules.sys.repository.RoleRepository;
import com.mok.scaffold.modules.sys.repository.UserRepository;
import com.mok.scaffold.modules.sys.vo.UserVo;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;

import cn.dev33.satoken.secure.BCrypt;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl extends CurdServiceImpl<User, Long, UserRepository> implements UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final UserConvert userConvert;

    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public Page<UserVo> selectPage(Predicate predicate, Pageable pageable, OrderSpecifier<?>... orders) {
        Page<User> page = searchPage(predicate, pageable, orders);
        List<UserVo> voList = userConvert.toVoList(page.getContent());

        // 推荐人
        List<Long> referrerIdList = voList.stream().map(UserVo::getReferrerId).filter(Objects::nonNull)
                .collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(referrerIdList)) {
            QUser qUser = QUser.user;
            List<Tuple> tuples = jpaQueryFactory.select(qUser.id, qUser.userName).from(qUser)
                    .where(ExpressionUtils.in(qUser.id, referrerIdList)).fetch();
            for (UserVo vo : voList) {
                Optional<Tuple> opt = tuples.stream().filter(x -> Objects.equals(vo.getReferrerId(), x.get(qUser.id)))
                        .findFirst();
                opt.ifPresent(tuple -> vo.setReferrerName(tuple.get(qUser.userName)));
            }
        }

        return new PageImpl<>(voList, pageable, page.getTotalElements());
    }

    /**
     * 根据用户名查找用户信息
     *
     * @param userName 用户名
     * @return 用户
     */
    @Override
    public Optional<User> findByUserName(@NonNull final String userName) {
        return userRepository.findByUserNameEquals(userName);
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
    @Transactional(rollbackOn = Exception.class)
    public User addUser(User user) {
        Optional<User> exists = findByUserName(user.getUserName());
        if (exists.isPresent()) {
            throw new RuntimeException("用户名[" + user.getUserName() + "]已存在");
        }

        if (!CollectionUtils.isEmpty(user.getRoles())) {
            List<Role> roleList = roleRepository
                    .findAllById(user.getRoles().stream().map(Role::getId).collect(Collectors.toList()));
            user.setRoles(new HashSet<>(roleList));
        }

        user.setPassword(BCrypt.hashpw(user.getPassword()));
        return saveOrUpdate(user);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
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
        old.setDept(user.getDept());
        old.setRoles(user.getRoles());
        old.setUserType(user.getUserType());

        if (!CollectionUtils.isEmpty(user.getRoles())) {
            List<Role> roleList = roleRepository
                    .findAllById(user.getRoles().stream().map(Role::getId).collect(Collectors.toList()));
            old.setRoles(new HashSet<>(roleList));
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
