package com.metrobank.account_service.service;

import com.metrobank.account_service.dto.AccountRequestDto;
import com.metrobank.account_service.dto.AccountResponseDto;
import com.metrobank.account_service.dto.TransactionRequestDto;
import com.metrobank.account_service.dto.TransactionResponseDto;
import com.metrobank.account_service.mapper.AccountMapper;
import com.metrobank.account_service.model.Account;
import com.metrobank.account_service.model.SavingsAccount;
import com.metrobank.account_service.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper mapper;

    @Transactional()
    public AccountResponseDto createAccount(AccountRequestDto requestDto){
        AccountResponseDto responseDto = new AccountResponseDto();

        Account account = mapper.toEntity(requestDto);
        account.setCustomerNumber(getCustomerNumber());

        //Check if there is an Account type in the request body then create a savings automatically
        if(requestDto.getAccountType() != null){
            SavingsAccount savingsAccount = new SavingsAccount();
            savingsAccount.setAccountType(requestDto.getAccountType());
            savingsAccount.setAccountNumber(String.valueOf(accountRepository.getNextAccountNumber()));

            account.addSavingsAccount(savingsAccount);
        }

        Account resultAccount = accountRepository.save(account);

        //check if account is created
        if(resultAccount.getId() == null){
            responseDto.setTransactionStatusCode(400);
            responseDto.setTransactionStatusDescription("Cannot create account");
        }

        //return the created account
        responseDto.setCustomerNumber(resultAccount.getCustomerNumber());
        responseDto.setTransactionStatusCode(201);
        responseDto.setTransactionStatusDescription("Customer account created");
        return responseDto;
    }

    public AccountResponseDto findByCustomerNumber(String customerNumber){
        AccountResponseDto responseDto = new AccountResponseDto();
        Account account = accountRepository.findByCustomerNumber(customerNumber)
                .orElseThrow(() -> new NullPointerException("Customer not found"));

        responseDto = mapper.toResponseDto(account);
        return responseDto;
    }

    @Transactional
    public TransactionResponseDto deposit(
            String customerNumber,
            String accountNumber,
            TransactionRequestDto request) {

        Account account = accountRepository.findByCustomerNumber(String.valueOf(customerNumber))
                .orElseThrow(() -> new NullPointerException("Customer not found"));

        SavingsAccount savings = account.getSavings()
                .stream()
                .filter(s -> s.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Savings account not found"));

        BigDecimal previous = savings.getAvailableBalance();
        BigDecimal newBalance = previous.add(request.getAmount());
        savings.setAvailableBalance(newBalance);

        TransactionResponseDto responseDto = new TransactionResponseDto();
        responseDto.setAccountNumber(accountNumber);
        responseDto.setAvailableBalance(newBalance);
        responseDto.setPreviousBalance(previous);
        responseDto.setTransactionAmount(request.getAmount());

        return responseDto;
    }

    @Transactional
    public TransactionResponseDto withdraw(
            String customerNumber,
            String accountNumber,
            TransactionRequestDto request) {

        Account account = accountRepository.findByCustomerNumber(String.valueOf(customerNumber))
                .orElseThrow(() -> new NullPointerException("Account not found"));

        SavingsAccount savings = account.getSavings()
                .stream()
                .filter(s -> s.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Savings account not found"));

        BigDecimal previous = savings.getAvailableBalance();
        BigDecimal newBalance = previous.subtract(request.getAmount());
        savings.setAvailableBalance(newBalance);

        TransactionResponseDto responseDto = new TransactionResponseDto();
        responseDto.setAccountNumber(accountNumber);
        responseDto.setAvailableBalance(newBalance);
        responseDto.setPreviousBalance(previous);
        responseDto.setTransactionAmount(request.getAmount());

        return responseDto;
    }

    private String getCustomerNumber(){
        return String.valueOf(accountRepository.getNextCustomerNumber());
    }
    private String getAccountNumber(){
        return String.valueOf(accountRepository.getNextAccountNumber());
    }


}
