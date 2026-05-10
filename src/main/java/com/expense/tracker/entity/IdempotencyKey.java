package com.expense.tracker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "idempotency_keys")
@Getter
@Setter
@NoArgsConstructor
public class IdempotencyKey {

    @Id
    private String key;

    private Long expenseId;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public IdempotencyKey(String key, Long expenseId) {
        this.key = key;
        this.expenseId = expenseId;
    }
}
