package com.metrobank.account_service.mapper;

import com.metrobank.account_service.dto.AccountRequestDto;
import com.metrobank.account_service.dto.AccountResponseDto;
import com.metrobank.account_service.dto.SavingsAccountDto;
import com.metrobank.account_service.model.Account;
import com.metrobank.account_service.model.SavingsAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    Account toEntity(AccountRequestDto dto);
    AccountRequestDto toDto(Account account);
    AccountResponseDto toResponseDto(Account account);

    SavingsAccount toSavingsDto(SavingsAccountDto savingsAccountDto);

    SavingsAccountDto toSavingsEntity(SavingsAccount savingsAccount);
}
