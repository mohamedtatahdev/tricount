package com.hb.spring.tricount.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;

    @ManyToMany(mappedBy = "members")
    private Set<GroupEntity> groups = new HashSet<>();

    @OneToMany(mappedBy = "paidBy")
    private List<ExpenseEntity> expensesPaid = new ArrayList<>();

    @OneToMany(mappedBy = "from")
    private List<SettlementEntity> settlementsSent = new ArrayList<>();

    @OneToMany(mappedBy = "to")
    private List<SettlementEntity> settlementsReceived = new ArrayList<>();

}
