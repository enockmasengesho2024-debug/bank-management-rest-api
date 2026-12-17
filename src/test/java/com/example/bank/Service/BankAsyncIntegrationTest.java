
package com.example.bank.Service;

import com.example.bank.config.AsyncConfig;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(BankAsyncIntegrationTest.TestConfig.class)

class BankAsyncIntegrationTest {

    @Configuration
    @EnableAsync
    @Import({AsyncConfig.class, BankNotificationService.class})
    static class TestConfig {
    }

    @Autowired
    private BankNotificationService notificationService;

    @Test
    void shouldExecuteAsyncOnBankExecutor() throws Exception {

        String callerThread =
                Thread.currentThread().getName();

        String workerThread = notificationService
                .getWorkerThreadName()
                .get(3, TimeUnit.SECONDS);

        System.out.println("Caller: " + callerThread);
        System.out.println("Worker: " + workerThread);

        assertTrue(workerThread.startsWith("bank-async-"));
        assertNotEquals(callerThread, workerThread);
    }

    @Test
    void shouldHandleNotificationFailure() throws Exception {

        String result = notificationService
                .simulateNotification("Fail Bank")
                .exceptionally(error -> {
                    System.out.println(
                            "Background error: " + error.getMessage()
                    );
                    return "FAILURE_HANDLED";
                })
                .get(3, TimeUnit.SECONDS);

        assertEquals("FAILURE_HANDLED", result);
    }
}
