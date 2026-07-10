package com.metrobank.account_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="account")
@ToString
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String customerNumber;

    private String customerName;

    private String customerMobile;

    @Column(name="email", unique = true)
    private String customerEmail;

    private String address1;

    private String address2;

    @ToString.Exclude
    @OneToMany(mappedBy = "account",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<SavingsAccount> savings = new ArrayList<>();

    public void addSavingsAccount(SavingsAccount savingsAccount){
        savings.add(savingsAccount);
        savingsAccount.setAccount(this);
    }

    public void removeSavingsAccount(SavingsAccount savingsAccount){
        savings.remove(savingsAccount);
        savingsAccount.setAccount(null);
    }
}
