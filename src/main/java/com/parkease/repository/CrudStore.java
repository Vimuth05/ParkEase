package com.parkease.repository;

import java.util.List;
import java.util.Optional;

public interface CrudStore<K, T> {

    T save(T entity);

    List<T> findAll();

    Optional<T> findById(K id);

    void deleteById(K id);
}
