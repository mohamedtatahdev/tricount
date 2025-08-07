package com.hb.spring.tricount.controller;

import com.hb.spring.tricount.business.ExpenseService;
import com.hb.spring.tricount.dto.expense.ExpenseCreateDTO;
import com.hb.spring.tricount.dto.expense.ExpenseListingAll;
import com.hb.spring.tricount.dto.expense.ExpenseResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping("/groups/{groupId}/expenses")
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @PathVariable Long groupId,
            @RequestBody ExpenseCreateDTO dto) {

        ExpenseResponseDTO created = expenseService.createExpense(dto, groupId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/groups/{groupId}/expenses")
    public ResponseEntity<List<ExpenseListingAll>> getAllExpensesByGroup(@PathVariable Long groupId) {
        List<ExpenseListingAll> expenses = expenseService.getAllExpensesByGroup(groupId);
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/expenses/{expenseId}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseById(@PathVariable Long expenseId) {
        ExpenseResponseDTO expense = expenseService.getExpenseById(expenseId);
        return ResponseEntity.ok(expense);
    }

    @PutMapping("/expenses/{expenseId}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
            @PathVariable Long expenseId,
            @RequestBody ExpenseCreateDTO dto) {

        ExpenseResponseDTO updated = expenseService.updateExpense(expenseId, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/expenses/{expenseId}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long expenseId) {
        expenseService.deleteExpense(expenseId);
        return ResponseEntity.noContent().build();
    }
}
