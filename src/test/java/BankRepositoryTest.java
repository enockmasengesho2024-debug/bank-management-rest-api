package com.example.bank.Repository;

import com.example.bank.Entity.Bank;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BankRepositoryTest {

    @Autowired
    private BankRepository repository;

    @Test
    void shouldSaveAndFindBank() {

        Bank bank = new Bank();
        bank.setName("Chase Bank");

        Bank saved = repository.save(bank);

        Bank found = repository.findById(saved.getId())
                .orElseThrow();

        assertEquals("Chase Bank", found.getName());
        assertNotNull(saved.getId());
    }

    @Test
    void shouldDeleteBank() {

        Bank bank = new Bank();
        bank.setName("Test Bank");

        Bank saved = repository.save(bank);

        repository.deleteById(saved.getId());

        assertFalse(repository.existsById(saved.getId()));
    }
}