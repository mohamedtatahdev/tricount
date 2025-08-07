package com.hb.spring.tricount.dto.expense;

import com.hb.spring.tricount.entity.ExpenseCategory;

public record ExpenseListingAll(ExpenseCategory category, String label, String paidBy, Double amount) {
}
