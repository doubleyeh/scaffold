package com.mok.scaffold.common.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.relational.core.query.Query;
import org.springframework.data.relational.core.sql.Select;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;

@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable>
    extends CrudRepository<T, ID>, PagingAndSortingRepository<T, ID> {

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
    @Transactional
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
     * @param query 查询条件
     * @param pageable 分页
     * @return 删除记录数
     */
    Page<T> listPage(Select select, Pageable pageable);
}
