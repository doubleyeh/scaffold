package com.mok.scaffold.common.service;

import com.fasterxml.classmate.GenericType;
import com.mok.scaffold.common.entity.BaseEntity;
import com.mok.scaffold.common.repository.BaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.relational.core.query.Query;
import org.springframework.data.relational.core.sql.Select;
import org.springframework.data.relational.core.sql.StatementBuilder;
import org.springframework.data.relational.core.sql.render.SqlRenderer;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@SuppressWarnings("unchecked")
@Slf4j
public abstract class CurdServiceImpl<T, ID extends Serializable, R extends BaseRepository<T, ID>>
    implements CurdService<T, ID> {

    @Autowired
    private R repository;

    /**
     * 新增
     *
     * @param entity 对象
     * @return 保存成功后的对象
     */
    @Override
    public T add(T entity) {
        return repository.save(entity);
    }

    /**
     * 软删除
     *
     * @param entity 记录
     */
    @Override
    public boolean delete(T entity) {
        return repository.deleteLogic((ID)((BaseEntity)entity).getId());
    }

    @Override
    public boolean deleteById(ID id) {
        return repository.deleteLogic(id);
    }

    /**
     * 批量软删除
     *
     * @param ids ID集合
     */
    @Override
    public boolean deleteByIds(Iterable<ID> ids) {
        for (ID id : ids) {
            if (!repository.deleteLogic(id)) {
                throw new RuntimeException("删除失败");
            }
        }
        return true;
    }

    /**
     * 真删除
     *
     * @param entity 记录
     * @return 删除数
     */
    @Override
    public boolean realDelete(T entity) {
        return repository.realDelete((ID)((BaseEntity)entity).getId());
    }

    /**
     * 批量-真删除
     *
     * @param ids ID集合
     * @return 删除数
     */
    @Override
    public boolean realDelete(Iterable<ID> ids) {
        return repository.realDelete(ids);
    }

    /**
     * 真删除-删除全部
     *
     * @return 删除数
     */
    @Override
    public boolean realDeleteAll() {
        return repository.realDeleteAll();
    }

    /**
     * 修改记录信息
     *
     * @param record 要修改的对象
     * @return 返回修改的记录
     */
    @Override
    public T update(T record) {
        return repository.save(record);
    }

    /**
     * 添加或修改记录
     *
     * @param record 要添加或修改的对象
     * @return 返回添加或修改的记录
     */
    @Override
    public T saveOrUpdate(T record) {
        return repository.save(record);
    }

    /**
     * 根据主键查询
     *
     * @param id 主键
     * @return 查询结果
     */
    @Override
    public Optional<T> get(ID id) {
        return repository.findById(id);
    }

    /**
     * 根据多个主键查询
     *
     * @param ids 主键集合
     * @return 查询结果, 如果无结果返回空集合
     */
    @Override
    public List<T> query(Iterable<ID> ids) {
        Iterable<T> iterable = repository.findAllById(ids);
        return StreamSupport.stream(iterable.spliterator(), false).collect(Collectors.toList());
    }

    /**
     * 查询所有结果
     *
     * @return 所有结果, 如果无结果则返回空集合
     */
    @Override
    public List<T> queryAll() {
        return (List<T>) repository.findAll();
    }

    @Override
    public Page<T> searchPage(Select select, Pageable pageable, Sort.Order... orders) {
        return repository.listPage(select, pageable);
    }
}
