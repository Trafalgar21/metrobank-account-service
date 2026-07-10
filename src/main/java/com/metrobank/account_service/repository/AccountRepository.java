package com.metrobank.account_service.repository;

import com.metrobank.account_service.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByCustomerNumber(String customerNumber);

    boolean existsByCustomerNumber(String customerNumber);

    @Query(value = "SELECT NEXT VALUE FOR CUSTOMER_NUMBER_SEQ", nativeQuery = true)
    Long getNextCustomerNumber();

    @Query(value = "SELECT NEXT VALUE FOR ACCOUNT_NUMBER_SEQ", nativeQuery = true)
    Long getNextAccountNumber();

}