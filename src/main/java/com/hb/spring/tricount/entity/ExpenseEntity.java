package com.hb.spring.tricount.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String label;
    private Double amount;
    private LocalDate createdAt = LocalDate.now();
    @Enumerated(EnumType.STRING)
    private ExpenseCategory expenseCategory;


    @ManyToOne
    private UserEntity paidBy;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private GroupEntity group;

}
