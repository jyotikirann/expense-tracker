package com.expense.tracker.util;

import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.entity.Expense;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {

    public Expense toEntity(ExpenseRequest request) {
        Expense e = new Expense();
        e.setAmount(request.getAmount());
        e.setCategory(request.getCategory());
        e.setDescription(request.getDescription());
        e.setDate(request.getDate());
        return e;
    }

    public ExpenseResponse toResponse(Expense e) {
        return ExpenseResponse.builder()
                .id(e.getId())
                .amount(e.getAmount())
                .category(e.getCategory())
                .description(e.getDescription())
                .date(e.getDate())
                .build();
    }
}
