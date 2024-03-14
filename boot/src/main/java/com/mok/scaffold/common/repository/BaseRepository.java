package com.mok.scaffold.common.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.io.Serializable;

public interface BaseRepository<T, ID extends Serializable>
    extends CrudRepository<T, ID>, PagingAndSortingRepository<T, ID> { }
