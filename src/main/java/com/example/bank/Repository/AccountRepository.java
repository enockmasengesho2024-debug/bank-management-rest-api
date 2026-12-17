package com.example.bank.repository;

import com.example.bank.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    List<Account> findByBank_Id(Long bankId);
}