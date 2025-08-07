package com.hb.spring.tricount.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @ManyToMany
    @JoinTable(
            name = "group_user",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<UserEntity> members = new HashSet<>();

    @OneToMany(mappedBy = "group")
    private Set<ExpenseEntity> expenses = new HashSet<>();

    @OneToMany(mappedBy = "group")
    private Set<SettlementEntity> settlements = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "created_by_id")
    private UserEntity createdBy;




}
