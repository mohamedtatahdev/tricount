package com.hb.spring.tricount.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SettlementEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private Boolean paid;

    @ManyToOne
    @JoinColumn(name = "payer_id")
    private UserEntity from;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private UserEntity to;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private GroupEntity group;



}
