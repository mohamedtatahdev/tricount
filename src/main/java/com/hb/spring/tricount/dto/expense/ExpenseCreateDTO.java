package com.hb.spring.tricount.dto.expense;

import com.hb.spring.tricount.entity.ExpenseCategory;

public record ExpenseCreateDTO(String label, Double amount, ExpenseCategory category, Long paidById) {

}
