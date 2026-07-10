package com.metrobank.account_service.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@Getter
@Setter
@ToString
public class SavingsAccountDto {

    private String accountNumber;
    private String accountType;
    private BigDecimal availableBalance;
}
