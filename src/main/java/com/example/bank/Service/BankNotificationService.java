package com.example.bank.Service;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletableFuture;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class BankNotificationService {

    @Async("bankTaskExecutor")
    public void sendNotification(String bankName) {

        System.out.println("Sending notification to " + bankName
               + "on thread " + Thread.currentThread().getName()
        );
    }

    @Async("bankTaskExecutor")
    public CompletableFuture<String> getWorkerThreadName() {

        String threadName = Thread.currentThread().getName();

        return CompletableFuture.completedFuture(threadName);
    }

    @Async("bankTaskExecutor")
    public CompletableFuture<String> simulateNotification(
            String bankName) {

        if (bankName.equals("Fail Bank")) {
            return CompletableFuture.failedFuture(
                    new IllegalStateException("Notification failed")
            );
        }

        return CompletableFuture.completedFuture(
                "Notification prepared for " + bankName
        );
    }

    @Async("bankTaskExecutor")
    public CompletableFuture<Boolean> hasActiveTransaction() {

        boolean active =
                TransactionSynchronizationManager
                        .isActualTransactionActive();

        return CompletableFuture.completedFuture(active);
    }
}


