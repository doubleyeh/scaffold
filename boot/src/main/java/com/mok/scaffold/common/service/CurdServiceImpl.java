package com.mok.scaffold.common.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.CaseFormat;
import com.mok.scaffold.common.entity.BaseEntity;
import com.mok.scaffold.common.repository.BaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;


@Slf4j
public abstract class CurdServiceImpl<T extends BaseEntity, ID extends Serializable, R extends BaseRepository<T, ID>>
    implements CurdService<T, ID> {


    @Autowired
    private BaseRepository<T, ID> repository;


    @Autowired
    protected ObjectMapper objectMapper;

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
        entity.setDeleted(1);
        entity.setUpdatedTime(LocalDateTime.now());
        return true;
    }

    @Override
    public boolean deleteById(ID id) {
        Optional<T> entity = repository.findById(id);
        return entity.filter(this::delete).isPresent();
    }

    /**
     * 批量软删除
     *
     * @param ids ID集合
     */
    @Override
    public boolean deleteByIds(Iterable<ID> ids) {
        List<T> list = (List<T>) repository.findAllById(ids);
        if(!list.isEmpty()){
            LocalDateTime now = LocalDateTime.now();
            list.forEach(e->{
                e.setDeleted(1);
                e.setUpdatedTime(now);
            });
            repository.saveAll(list);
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
        repository.delete(entity);
        return true;
    }

    /**
     * 批量-真删除
     *
     * @param ids ID集合
     * @return 删除数
     */
    @Override
    public boolean realDelete(Iterable<ID> ids) {
        repository.deleteAllById(ids);
        return true;
    }

    /**
     * 真删除-删除全部
     *
     * @return 删除数
     */
    @Override
    public boolean realDeleteAll() {
        repository.deleteAll();
        return true;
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
    public Page<T> searchPage(String tableName, Map<String, Object> conditions, Sort sort, Pageable pageable) {
        //return selectPage(tableName, conditions, sort, pageable);
        return new PageImpl<>(Collections.emptyList(), pageable, 0);
    }

    @Override
    public Map<String,Object> toMap(Object object){
        if(Objects.isNull(object)){
            return Collections.emptyMap();
        }

        TreeMap<String,Object> map = objectMapper.convertValue(object, new TypeReference<>() {
        });

        Map<String,Object> res = new TreeMap<>();
        for(Map.Entry<String,Object> entry : map.sequencedEntrySet()){
            if(Objects.nonNull(entry.getValue())){
                res.put(CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, entry.getKey()), entry.getValue());
            }
        }

        return res;
    }

    //@Override
    //public Page<T> selectPage(String tableName, Map<String, Object> conditions, Sort sort, Pageable pageable) {
    //    StringBuilder whereClause = new StringBuilder();
    //    StringBuilder orderByClause = new StringBuilder();
    //    MapSqlParameterSource parameters = new MapSqlParameterSource();
    //    int index = 0;
    //    for (Map.Entry<String, Object> entry : conditions.entrySet()) {
    //        if (index > 0) {
    //            whereClause.append(" AND ");
    //        }
    //        whereClause.append(entry.getKey()).append(" = :").append(entry.getKey());
    //        parameters.addValue(entry.getKey(), entry.getValue());
    //        index++;
    //    }
    //
    //    if(Objects.nonNull(sort)){
    //        for (Sort.Order order : sort) {
    //            if (!orderByClause.isEmpty()) {
    //                orderByClause.append(", ");
    //            }
    //            orderByClause.append(order.getProperty()).append(" ").append(order.isAscending() ? "ASC" : "DESC");
    //        }
    //    }
    //
    //    String sql = "SELECT * FROM " + tableName + " WHERE " + whereClause + " ORDER BY " + orderByClause;
    //
    //    String countSql = "SELECT COUNT(*) FROM " + tableName + " WHERE " + whereClause;
    //
    //    return selectPage(sql, countSql, parameters, pageable);
    //}
    //
    //@Override
    //public Page<T> selectPage(String sql, String countSql, MapSqlParameterSource parameters, Pageable pageable) {
    //    RowMapper<T> entityRowMapper = (RowMapper<T>) getEntityRowMapper(this.clazz);
    //
    //    parameters.addValue("limit", pageable.getPageSize());
    //    parameters.addValue("offset", (pageable.getPageNumber() - 1) * pageable.getPageSize());
    //
    //    String _sql = sql + " LIMIT :limit OFFSET :offset";
    //    List<T> entities = namedParameterJdbcTemplate.query(_sql, parameters, entityRowMapper);
    //
    //    Long total = namedParameterJdbcTemplate.queryForObject(countSql, parameters, Long.class);
    //
    //    return new PageImpl<>(entities, pageable, total);
    //}
    //
    //private EntityRowMapper<?> getEntityRowMapper(Class<?> type) {
    //    return new EntityRowMapper<>(context.getRequiredPersistentEntity(type), converter);
    //}
}
