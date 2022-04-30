package com.mok.scaffold.common.repository;

import com.mok.scaffold.common.entity.BaseEntity;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;
import com.querydsl.jpa.JPQLQuery;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.support.JpaEntityInformationSupport;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.data.jpa.repository.support.QuerydslJpaPredicateExecutor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.data.querydsl.SimpleEntityPathResolver;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

@SuppressWarnings("unchecked")
public class BaseRepositoryImpl<T, ID extends Serializable> extends SimpleJpaRepository<T, ID>
    implements BaseRepository<T, ID> {

  private final Class<T> domainClass;
  private final EntityManager em;

  protected final JPAQueryFactory jpaQueryFactory;
  protected final QuerydslJpaPredicateExecutor<T> jpaPredicateExecutor;
  private final EntityPath<T> path;
  protected final Querydsl querydsl;

  public BaseRepositoryImpl(Class domainClass, EntityManager entityManager) {
    super(domainClass, entityManager);
    this.domainClass = domainClass;
    this.em = entityManager;

    this.jpaPredicateExecutor =
        new QuerydslJpaPredicateExecutor<T>(
            JpaEntityInformationSupport.getEntityInformation(domainClass, em),
            em,
            SimpleEntityPathResolver.INSTANCE,
            getRepositoryMethodMetadata());
    this.jpaQueryFactory = new JPAQueryFactory(em);
    this.path = SimpleEntityPathResolver.INSTANCE.createPath(domainClass);
    this.querydsl = new Querydsl(em, new PathBuilder<T>(path.getType(), path.getMetadata()));
  }

  @Override
  public boolean support(String modelType) {
    return domainClass.getName().equals(modelType);
  }

  /**
   * 软删除
   *
   * @param id ID
   * @param deleted 删除状态
   */
  @Override
  @Modifying
  @Transactional
  public boolean updateDeletedById(ID id, Integer deleted) {
    BaseEntity t = (BaseEntity) this.getById(id);
    t.setDeleted(deleted);
    this.saveAndFlush((T) t);
    return true;
  }

  @Override
  @Modifying
  @Transactional
  public boolean realDelete(ID id) {
    Query query = this.em.createQuery("DELETE from " + domainClass.getName() + " WHERE id = ?1");
    query.setParameter(1, id);
    return query.executeUpdate() == 1;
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
    Query query = this.em.createQuery("DELETE from " + domainClass.getName() + " WHERE id in ?1");
    query.setParameter(1, ids);
    return query.executeUpdate() == ((Collection<ID>) ids).size();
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
    Query query = this.em.createQuery("DELETE from " + domainClass.getName());
    return query.executeUpdate() > 0;
  }

  @Override
  public Page<T> selectPage(Predicate predicate, Pageable pageable, OrderSpecifier<?>... orders) {
    final JPAQuery<T> countQuery = jpaQueryFactory.selectFrom(path);
    if (Objects.nonNull(predicate)) {
      countQuery.where(predicate);
    }

    JPQLQuery<T> query = querydsl.applyPagination(pageable, countQuery);
    if (Objects.nonNull(orders) && orders.length > 0) {
      query.orderBy(orders);
    }
    return PageableExecutionUtils.getPage(query.fetch(), pageable, countQuery::fetchCount);
  }
}
