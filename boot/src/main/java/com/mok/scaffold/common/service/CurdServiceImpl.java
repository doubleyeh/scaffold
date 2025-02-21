package com.mok.scaffold.common.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.CaseFormat;
import com.mok.scaffold.common.entity.BaseEntity;
import com.mok.scaffold.common.repository.BaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;


@Slf4j
@CacheConfig(cacheNames = {"curdService"})
public abstract class CurdServiceImpl<T extends BaseEntity, ID extends Serializable, R extends BaseRepository<T, ID>>
    implements CurdService<T, ID> {


    @Autowired
    private BaseRepository<T, ID> repository;


    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    protected JdbcClient jdbcClient;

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
    @CacheEvict(key = "#entity.id")
    public boolean delete(T entity) {
        entity.setDeleted(1);
        entity.setUpdatedTime(LocalDateTime.now());
        return true;
    }

    @Override
    @CacheEvict(key = "#id")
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
    @CacheEvict(allEntries = true)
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
    @CacheEvict(key = "#entity.id")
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
    @CacheEvict(allEntries = true)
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
    @CacheEvict(allEntries = true)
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
    @CachePut(key = "#record.id")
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
    @CachePut(key = "#record.id")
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
    @Cacheable(key = "#id")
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
    @Cacheable(key = "#ids")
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
    public Map<String,Object> toMap(Object object){
        if(Objects.isNull(object)){
            return Collections.emptyMap();
        }

        TreeMap<String,Object> map = objectMapper.convertValue(object, new TypeReference<>() {
        });

        Map<String,Object> res = new TreeMap<>();
        for(Map.Entry<String,Object> entry : map.sequencedEntrySet()){
            if(Objects.nonNull(entry.getValue()) && StringUtils.isNotBlank(entry.getValue().toString())){
                res.put(CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, entry.getKey()), entry.getValue());
            }
        }

        return res;
    }

    @Override
    @Cacheable(key = "#ids")
    public List<T> findAllById(List<ID> ids){
        return (List<T>) repository.findAllById(ids);
    }

    @Override
    public Page<T> selectPage(String tableName, Class<T> clazz, Map<String, Object> conditions, Pageable pageable) {
        StringBuilder whereClause = new StringBuilder();
        StringBuilder orderByClause = new StringBuilder();
        int index = 0;
        for (Map.Entry<String, Object> entry : conditions.entrySet()) {
            if (index > 0) {
                whereClause.append(" AND ");
            }
            whereClause.append(entry.getKey()).append(" = :").append(entry.getKey());
            index++;
        }

        for (Sort.Order order : pageable.getSort()) {
            if (!orderByClause.isEmpty()) {
                orderByClause.append(", ");
            }
            orderByClause.append(CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, order.getProperty())).append(" ").append(order.isAscending() ? "ASC" : "DESC");
        }

        String sql = "SELECT * FROM " + tableName +
                (StringUtils.isNotBlank(whereClause) ? " WHERE " + whereClause : "")  +
                (StringUtils.isNotBlank(orderByClause) ? " ORDER BY " + orderByClause : "");

        String countSql = "SELECT COUNT(*) FROM " + tableName + (StringUtils.isNotBlank(whereClause) ? " WHERE " + whereClause : "");

        return selectPage(sql, countSql, clazz, conditions, pageable);
    }

    @Override
    public Page<T> selectPage(String sql, String countSql, Class<T> clazz, Map<String,Object> parameters, Pageable pageable) {

        long total = jdbcClient.sql(countSql)
                .params(parameters)
                .query(Long.class).single();
        if(total <= 0){
            return new PageImpl<>(Collections.emptyList(), pageable, total);
        }

        // postgresql
        //parameters.put("limit", pageable.getPageSize());
        //parameters.put("offset", (pageable.getPageNumber()-1) * pageable.getPageSize());
        //String _sql = sql + " LIMIT :limit OFFSET :offset";

        // mysql
        parameters.put("offset", (pageable.getPageNumber() > 0 ? pageable.getPageNumber()-1 : pageable.getPageNumber()) * pageable.getPageSize());
        parameters.put("limit", pageable.getPageSize());
        String _sql = sql + " LIMIT :offset,:limit";
        List<T> entities = jdbcClient.sql(_sql)
                .params(parameters)
                .query(clazz).list();

        return new PageImpl<>(entities, pageable, total);
    }
}
