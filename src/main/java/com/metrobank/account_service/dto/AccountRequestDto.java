package com.metrobank.account_service.dto;

import com.metrobank.account_service.model.AccountType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@ToString
public class AccountRequestDto {

    private String customerNumber;

    @NotBlank
    private String customerName;

    @NotBlank
    private String customerMobile;

    @Email
    @NotBlank
    private String customerEmail;

    @NotBlank
    private String address1;

    private String address2;

    @NotNull
    private AccountType accountType;

}
