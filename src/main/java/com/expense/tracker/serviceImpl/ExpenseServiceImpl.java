package com.expense.tracker.serviceImpl;

import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.IdempotencyKey;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.repository.ExpenseRepository;
import com.expense.tracker.repository.ExpenseSpecification;
import com.expense.tracker.repository.IdempotencyRepository;
import com.expense.tracker.service.ExpenseService;
import com.expense.tracker.util.ExpenseMapper;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final IdempotencyRepository idempotencyRepository;
    private final ExpenseMapper mapper;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,
                              IdempotencyRepository idempotencyRepository,
                              ExpenseMapper mapper) {
        this.expenseRepository = expenseRepository;
        this.idempotencyRepository = idempotencyRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request, String key) {
        if (key != null) {
            Optional<IdempotencyKey> existing = idempotencyRepository.findByKey(key);
            if (existing.isPresent()) {
                Expense expense = expenseRepository.findById(existing.get().getExpenseId())
                        .orElseThrow(() -> new ResourceNotFoundException("Expense not found for idempotency key"));
                return mapper.toResponse(expense);
            }
        }

        Expense saved = expenseRepository.save(mapper.toEntity(request));

        if (key != null) {
            idempotencyRepository.save(new IdempotencyKey(key, saved.getId()));
        }

        return mapper.toResponse(saved);
    }

    @Override
    public Page<ExpenseResponse> getExpenses(String category, BigDecimal minAmount, BigDecimal maxAmount,
                                              LocalDate fromDate, LocalDate toDate, Pageable pageable) {
        Specification<Expense> spec = Specification
                .where(ExpenseSpecification.hasCategory(category))
                .and(ExpenseSpecification.amountBetween(minAmount, maxAmount))
                .and(ExpenseSpecification.dateBetween(fromDate, toDate));

        return expenseRepository.findAll(spec, pageable).map(mapper::toResponse);
    }
}
