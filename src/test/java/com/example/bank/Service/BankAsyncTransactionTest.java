
package com.example.bank.Service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BankAsyncTransactionTest {

    @Autowired
    private BankNotificationService notificationService;

    @Test
    @Transactional
    void shouldNotShareTransactionWithAsyncThread()
            throws Exception {

        boolean callerActive =
                TransactionSynchronizationManager
                        .isActualTransactionActive();

        boolean workerActive = notificationService
                .hasActiveTransaction()
                .get(3, TimeUnit.SECONDS);

        assertTrue(callerActive);
        assertFalse(workerActive);
    }
}
