package com.metrobank.account_service.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionResponseDto {

    private String accountNumber;

    private BigDecimal previousBalance;

    private BigDecimal transactionAmount;

    private BigDecimal availableBalance;

}
