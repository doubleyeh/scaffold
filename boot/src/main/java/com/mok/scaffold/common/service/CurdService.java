package com.mok.scaffold.common.service;

import com.mok.scaffold.common.entity.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface CurdService<T extends BaseEntity, ID> {

    /**
     * 新增
     *
     * @param entity 对象
     * @return 保存成功后的对象
     */
    T add(T entity);

    /**
     * 软删除
     *
     * @param entity 记录
     */
    boolean delete(T entity);

    /**
     * 软删除
     *
     * @param id ID
     * @return 结果
     */
    boolean deleteById(ID id);

    /**
     * 批量软删除
     *
     * @param ids ID集合
     */
    boolean deleteByIds(Iterable<ID> ids);

    /**
     * 真删除
     *
     * @param entity 对象
     * @return 删除数
     */
    boolean realDelete(T entity);

    /**
     * 批量-真删除
     *
     * @param ids ID集合
     * @return 删除数
     */
    boolean realDelete(Iterable<ID> ids);

    /**
     * 真删除-删除全部
     *
     * @return 删除数
     */
    boolean realDeleteAll();

    /**
     * 修改记录信息
     *
     * @param record 要修改的对象
     * @return 返回修改的记录
     */
    T update(T record);

    /**
     * 添加或修改记录
     *
     * @param record 要添加或修改的对象
     * @return 返回添加或修改的记录
     */
    T saveOrUpdate(T record);

    /**
     * 根据主键查询
     *
     * @param id 主键
     * @return 查询结果, 无结果时返回{@code null}
     */
    Optional<T> get(ID id);

    /**
     * 根据多个主键查询
     *
     * @param ids 主键集合
     * @return 查询结果, 如果无结果返回空集合
     */
    List<T> query(Iterable<ID> ids);

    /**
     * 查询所有结果
     *
     * @return 所有结果, 如果无结果则返回空集合
     */
    List<T> queryAll();

    Page<T> searchPage(String tableName, Map<String, Object> conditions, Sort sort, Pageable pageable);

    Map<String,Object> toMap(Object object);

    //Page<T> selectPage(String tableName, Map<String, Object> conditions, Sort sort, Pageable pageable);
    //
    //Page<T> selectPage(String sql, String countSql, MapSqlParameterSource parameters, Pageable pageable);
}
