package com.expense.tracker.controller;

import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.dto.PagedResponse;
import com.expense.tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> create(
            @Valid @RequestBody ExpenseRequest request,
            @RequestHeader(value = "Idempotency-Key", required = false) String key) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(expenseService.createExpense(request, key));
    }

    @GetMapping
    public ResponseEntity<PagedResponse<ExpenseResponse>> get(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(required = false) BigDecimal maxAmount,
            @RequestParam(required = false) LocalDate fromDate,
            @RequestParam(required = false) LocalDate toDate,
            Pageable pageable) {

        return ResponseEntity.ok(PagedResponse.from(
                expenseService.getExpenses(category, minAmount, maxAmount, fromDate, toDate, pageable)));
    }
}
