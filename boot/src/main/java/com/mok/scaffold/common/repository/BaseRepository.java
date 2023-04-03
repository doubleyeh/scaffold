package com.mok.scaffold.common.repository;

import java.io.Serializable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;

@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable>
    extends JpaRepository<T, ID>, PagingAndSortingRepository<T, ID>, JpaSpecificationExecutor<T> {

    boolean support(String modelType);

    /**
     * 软删除
     *
     * @param id ID
     * @param deleted 删除状态
     */
    @Modifying
    @Transactional
    boolean updateDeletedById(ID id, Integer deleted);

    /**
     * 根据ID软删除
     *
     * @param id 记录ID
     */
    default boolean deleteLogic(ID id) {
        return updateDeletedById(id, 1);
    }

    /**
     * 真删除
     *
     * @param id ID
     * @return 删除记录数
     */
    @Modifying
    @Transactional
    boolean realDelete(ID id);

    /**
     * 真删除
     *
     * @param ids ID
     * @return 删除记录数
     */
    @Modifying
    @Transactional
    boolean realDelete(Iterable<ID> ids);

    /**
     * 真删除-删除全部
     *
     * @return 删除记录数
     */
    @Modifying
    @Transactional
    boolean realDeleteAll();

    /**
     * 公共分页查询
     *
     * @param predicate 查询条件
     * @param pageable 分页
     * @param orders 排序
     * @return 删除记录数
     */
    Page<T> selectPage(Predicate predicate, Pageable pageable, OrderSpecifier<?>... orders);
}
