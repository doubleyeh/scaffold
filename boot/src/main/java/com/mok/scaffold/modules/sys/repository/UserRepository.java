package com.mok.scaffold.modules.sys.repository;

import java.util.Optional;

import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.common.utils.JpaDslUtil;
import com.mok.scaffold.modules.sys.entity.QUser;
import com.mok.scaffold.modules.sys.entity.User;

@Repository
public interface UserRepository extends BaseRepository<User, Long>, QuerydslBinderCustomizer<QUser> {

    @Override
    default void customize(QuerydslBindings bindings, QUser user) {
        bindings.bind(user.userType).first((((path, value) -> user.userType.eq(value))));
        bindings.bind(user.state).first((((path, value) -> user.state.eq(value))));
        bindings.bind(user.referrerId).first((((path, value) -> user.referrerId.eq(value))));
        bindings.bind(user.gender).first((((path, value) -> user.gender.eq(value))));
        bindings.bind(user.userName)
            .first(((path, value) -> user.userName.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
        bindings.bind(user.phone).first(((path, value) -> user.phone.likeIgnoreCase(JpaDslUtil.addLikePercent(value))));
    }

    /**
     * 根据用户名查找 用户
     *
     * @param userName 用户
     * @return 用户
     */
    Optional<User> findByUserNameEquals(String userName);

    /**
     * 根据手机号查找 用户
     *
     * @param phone 手机号
     * @return 用户
     */
    Optional<User> findByPhoneEquals(String phone);
}
