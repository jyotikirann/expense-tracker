package com.expense.tracker.service;

import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface ExpenseService {
    ExpenseResponse createExpense(ExpenseRequest request, String key);
    Page<ExpenseResponse> getExpenses(String category, BigDecimal minAmount, BigDecimal maxAmount,
                                      LocalDate fromDate, LocalDate toDate, Pageable pageable);
}
