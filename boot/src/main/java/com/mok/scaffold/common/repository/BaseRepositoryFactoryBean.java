package com.mok.scaffold.common.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactoryBean;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.core.RepositoryInformation;
import org.springframework.data.repository.core.RepositoryMetadata;
import org.springframework.data.repository.core.support.RepositoryFactorySupport;
import org.springframework.lang.NonNull;

import jakarta.persistence.EntityManager;

public class BaseRepositoryFactoryBean<R extends JpaRepository<T, I>, T, I extends Serializable>
        extends JpaRepositoryFactoryBean<R, T, I> {

    public BaseRepositoryFactoryBean(Class<? extends R> repositoryInterface) {
        super(repositoryInterface);
    }

    @Override
    protected @NonNull RepositoryFactorySupport createRepositoryFactory(@NonNull EntityManager em) {
        return new CustomerRepositoryFactory<T, I>(em);
    }

    private static class CustomerRepositoryFactory<T, I extends Serializable> extends JpaRepositoryFactory {

        private final EntityManager em;

        public CustomerRepositoryFactory(EntityManager em) {
            super(em);
            this.em = em;
        }

        @Override
        protected @NonNull JpaRepositoryImplementation<?, ?> getTargetRepository(RepositoryInformation information,
                @NonNull EntityManager entityManager) {
            return new BaseRepositoryImpl<T, I>(information.getDomainType(), em);
        }

        @Override
        protected @NonNull Class<?> getRepositoryBaseClass(@NonNull RepositoryMetadata metadata) {
            return BaseRepositoryImpl.class;
        }
    }
}
