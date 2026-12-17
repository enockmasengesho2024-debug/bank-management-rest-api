package com.example.bank.Service;

import com.example.bank.Entity.Account;
import com.example.bank.Entity.Bank;
import com.example.bank.repository.AccountRepository;
import com.example.bank.Repository.BankRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final BankRepository bankRepository;

    public AccountService(
            AccountRepository accountRepository,
            BankRepository bankRepository) {

        this.accountRepository = accountRepository;
        this.bankRepository = bankRepository;
    }

    public Account createAccount(
            Long bankId, String accountType) {

        Bank bank = bankRepository.findById(bankId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Bank not found"
                        )
                );

        Account account = new Account();
        account.setAccountType(accountType);
        account.setBank(bank);

        return accountRepository.save(account);
    }

    public List<Account> getAccountsByBankId(Long bankId) {
        return accountRepository.findByBank_Id(bankId);
    }

    public Account updateAccount(
            Long bankId, Long accountId, String accountType) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found"));

        if (!account.getBank().getId().equals(bankId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Account not found");
        }

        account.setAccountType(accountType);

        return accountRepository.save(account);
    }

    public void deleteAccount(Long bankId, Long accountId) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Account not found"
                ));

        if (!account.getBank().getId().equals(bankId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Account not found"
            );
        }

        accountRepository.delete(account);
    }
}