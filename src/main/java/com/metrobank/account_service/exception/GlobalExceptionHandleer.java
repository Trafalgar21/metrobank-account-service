package com.metrobank.account_service.exception;

import com.metrobank.account_service.dto.AccountResponseDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandleer {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AccountResponseDto> handleValidation(MethodArgumentNotValidException ex){
        AccountResponseDto responseDto = new AccountResponseDto();
        responseDto.setTransactionStatusCode(400);
        responseDto.setTransactionStatusDescription(ex.getMessage());

        return ResponseEntity.badRequest().body(responseDto);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<AccountResponseDto> handle(DataIntegrityViolationException ex) {

        AccountResponseDto responseDto = new AccountResponseDto();
        responseDto.setTransactionStatusCode(409);
        responseDto.setTransactionStatusDescription(ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(responseDto);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<AccountResponseDto> handle(NullPointerException ex) {

        AccountResponseDto responseDto = new AccountResponseDto();
        responseDto.setTransactionStatusCode(404);
        responseDto.setTransactionStatusDescription(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseDto);
    }

}
