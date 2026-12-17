package com.example.bank.Repository;



import com.example.bank.Entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository  extends JpaRepository<Bank, Long> {

}
