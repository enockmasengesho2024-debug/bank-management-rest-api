
package com.example.bank.Service;

import com.example.bank.Entity.Bank;
import com.example.bank.Repository.BankRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(BankRollbackTest.TestConfig.class)
class BankRollbackTest {

    @Autowired
    private BankRepository repository;

    @Autowired
    private RollbackService service;

    @Test
    void shouldRollbackWhenBankCreationFails() {

        long before = repository.count();

        assertThrows(
                IllegalStateException.class,
                () -> service.createThenFail()
        );

        assertEquals(before, repository.count());
    }

    @TestConfiguration
    static class TestConfig {

        @Bean
        RollbackService rollbackService(BankRepository repository) {
            return new RollbackService(repository);
        }
    }

    static class RollbackService {

        private final BankRepository repository;

        RollbackService(BankRepository repository) {
            this.repository = repository;
        }

        @Transactional
        public void createThenFail() {

            Bank bank = new Bank();
            bank.setName("Rollback Practice");
            bank.setEmail("practice@example.com");

            repository.saveAndFlush(bank);

            throw new IllegalStateException("Simulated failure");
        }
    }
}
