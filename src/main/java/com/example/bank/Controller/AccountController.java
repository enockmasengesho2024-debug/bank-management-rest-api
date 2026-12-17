package com.example.bank.controller;

import com.example.bank.dto.AccountRequest;
import com.example.bank.Entity.Account;
import com.example.bank.Service.AccountService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banks/{bankId}/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping
    public List<Account> getAccountsByBankId(@PathVariable Long bankId) {
       return service.getAccountsByBankId(bankId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account createAccount(
            @PathVariable Long bankId,
            @Valid @RequestBody AccountRequest request) {

        return service.createAccount(
                bankId, request.accountType()
        );
    }

    @PutMapping("/{accountId}")
    public Account updateAccount(
            @PathVariable Long bankId,
            @PathVariable Long accountId,
            @Valid @RequestBody AccountRequest request) {

        return service.updateAccount(
                bankId, accountId, request.accountType()
        );
    }

    @DeleteMapping("/{accountId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(
            @PathVariable Long bankId,
            @PathVariable Long accountId) {

        service.deleteAccount(bankId, accountId);
    }
}