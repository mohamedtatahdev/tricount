package com.hb.spring.tricount.dto.expense;

import java.time.LocalDate;

public record ExpenseResponseDTO(Long id,
                                 String label,
                                 Double amount,
                                 LocalDate createdAt,
                                 String paidBy,
                                 Long groupId,
                                 String category) {
}
