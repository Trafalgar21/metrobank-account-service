package com.metrobank.account_service.controller;

import com.metrobank.account_service.dto.AccountRequestDto;
import com.metrobank.account_service.dto.AccountResponseDto;
import com.metrobank.account_service.dto.TransactionRequestDto;
import com.metrobank.account_service.dto.TransactionResponseDto;
import com.metrobank.account_service.service.AccountService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    @PostMapping
    public AccountResponseDto createAccount(@RequestBody AccountRequestDto requestDto){
        AccountResponseDto accountResponseDto = accountService.createAccount(requestDto);
        return accountResponseDto;
    }

    @GetMapping("{customerNumber}")
    public AccountResponseDto getAccount(@PathVariable String customerNumber){
        AccountResponseDto responseDto = accountService.findByCustomerNumber(customerNumber);
        return responseDto;
    }

    @PostMapping("/{customerNumber}/{accountNumber}/deposit")
    public ResponseEntity<TransactionResponseDto> deposit(
            @PathVariable String customerNumber,
            @PathVariable String accountNumber,
            @Valid @RequestBody TransactionRequestDto request) {

        return ResponseEntity.ok(
                accountService.deposit(customerNumber, accountNumber, request)
        );
    }

    @PostMapping("/{customerNumber}/{accountNumber}/withdraw")
    public ResponseEntity<TransactionResponseDto> withdraw(
            @PathVariable String customerNumber,
            @PathVariable String accountNumber,
            @Valid @RequestBody TransactionRequestDto request) {

        return ResponseEntity.ok(
                accountService.withdraw(customerNumber, accountNumber, request)
        );
    }

}
