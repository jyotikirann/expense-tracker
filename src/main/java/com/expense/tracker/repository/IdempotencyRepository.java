package com.expense.tracker.repository;

import com.expense.tracker.entity.IdempotencyKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IdempotencyRepository extends JpaRepository<IdempotencyKey, Long> {

    boolean existsByKey(String key);
    Optional<IdempotencyKey> findByKey(String key);

}
