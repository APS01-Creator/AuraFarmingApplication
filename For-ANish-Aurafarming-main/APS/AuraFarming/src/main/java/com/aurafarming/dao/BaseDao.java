package com.aurafarming.dao;

import java.util.List;
import java.util.Optional;

public interface BaseDao<T, K> {
    List<T> findAll();

    Optional<T> findById(K id);

    void save(T data);

    void update(T data);
}
