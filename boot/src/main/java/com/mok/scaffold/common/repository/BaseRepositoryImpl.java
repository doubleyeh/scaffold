package com.mok.scaffold.common.repository;

import com.fasterxml.classmate.GenericType;
import com.mok.scaffold.common.entity.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.core.JdbcAggregateOperations;
import org.springframework.data.jdbc.core.convert.EntityRowMapper;
import org.springframework.data.jdbc.core.convert.JdbcConverter;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.support.SimpleJdbcRepository;
import org.springframework.data.mapping.PersistentEntity;
import org.springframework.data.relational.core.mapping.RelationalMappingContext;
import org.springframework.data.relational.core.query.Query;
import org.springframework.data.relational.core.sql.Select;
import org.springframework.data.relational.core.sql.render.SqlRenderer;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("unchecked")
public class BaseRepositoryImpl<T, ID extends Serializable> extends SimpleJdbcRepository<T, ID>
        implements BaseRepository<T, ID> {

    private final Class<T> domainClass;

    private final JdbcAggregateOperations entityOperations;

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final SqlRenderer sqlRenderer = SqlRenderer.create();
    private final RelationalMappingContext context;
    private final JdbcConverter converter;

    public BaseRepositoryImpl(JdbcAggregateOperations entityOperations, PersistentEntity<T, ?> entity, JdbcConverter converter, NamedParameterJdbcTemplate namedParameterJdbcTemplate, RelationalMappingContext context, JdbcConverter converter1) {
        super(entityOperations, entity, converter);
        this.domainClass = entity.getType();
        this.entityOperations = entityOperations;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.context = context;
        this.converter = converter1;
    }

    @Override
    public boolean support(String modelType) {
        return domainClass.getName().equals(modelType);
    }

    /**
     * 软删除
     *
     * @param id      ID
     * @param deleted 删除状态
     */
    @Override
    @Modifying
    @Transactional
    public boolean updateDeletedById(ID id, Integer deleted) {
        BaseEntity t = (BaseEntity) this.entityOperations.findById(id, this.domainClass);
        if(Objects.isNull(t)){
            throw new RuntimeException("记录不存在");
        }
        t.setDeleted(deleted);
        this.entityOperations.save((T) t);
        return true;
    }

    @Override
    @Modifying
    @Transactional
    public boolean realDelete(ID id) {
        this.entityOperations.deleteById(id, domainClass);
        return true;
    }

    /**
     * 真删除
     *
     * @param ids ID
     * @return 删除记录数
     */
    @Override
    @Modifying
    @Transactional
    public boolean realDelete(Iterable<ID> ids) {
        this.entityOperations.deleteAllById(ids, domainClass);
        return true;
    }

    /**
     * 真删除-删除全部
     *
     * @return 删除记录数
     */
    @Override
    @Modifying
    @Transactional
    public boolean realDeleteAll() {
        this.entityOperations.deleteAll(domainClass);
        return true;
    }

    @Override
    public Page<T> listPage(Select select, Pageable pageable) {
        RowMapper<T> entityRowMapper = (RowMapper<T>) getEntityRowMapper(domainClass);
        List<T> list = this.namedParameterJdbcTemplate.query(sqlRenderer.render(select), entityRowMapper);
    }

    private EntityRowMapper<?> getEntityRowMapper(Class<?> type) {
        return new EntityRowMapper<>(context.getRequiredPersistentEntity(type), converter);
    }

    private BeanPropertyRowMapper<T> getBeanPropertyRowMapper(Class<T> mappedClass) {
        return BeanPropertyRowMapper.newInstance(mappedClass);
    }

}
