package com.metrobank.account_service.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Table
@Entity
@Getter
@Setter
@ToString
public class SavingsAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private BigDecimal availableBalance = BigDecimal.ZERO;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name="account_id")
    private Account account;
}