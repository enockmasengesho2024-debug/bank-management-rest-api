package com.example.bank.config;

import org.junit.jupiter.api.Test;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.core.task.TaskRejectedException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

class BankExecutorTest {

    @Test
    void shouldRunOnBackgroundThread() throws Exception {

        var executor = new AsyncConfig().bankTaskExecutor();
        executor.initialize();

        try {
            CompletableFuture<String> result =
                    new CompletableFuture<>();

            executor.execute(() -> {
                String threadName =
                        Thread.currentThread().getName();

                result.complete(threadName);
            });

            String name = result.get(3, TimeUnit.SECONDS);

            System.out.println("Actual" + name);

            assertTrue(name.startsWith("bank-async-"));
        } finally {
            executor.shutdown();
        }
    }


    @Test
    void shouldRejectWhenPoolAndQueueAreFull() throws Exception {

        ThreadPoolTaskExecutor executor =
                new ThreadPoolTaskExecutor();

        executor.setCorePoolSize(1);
        executor.setMaxPoolSize(1);
        executor.setQueueCapacity(1);
        executor.initialize();

        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);

        try {
            // First task occupies the worker thread
            executor.execute(() -> {
                started.countDown();
                try {
                    release.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            assertTrue(started.await(3, TimeUnit.SECONDS));

            // Second task waits in the queue
            executor.execute(() -> { });

            // Third task exceeds the available capacity
            assertThrows(
                    TaskRejectedException.class,
                    () -> executor.execute(() -> { })
            );

        } finally {
            release.countDown();
            executor.shutdown();
        }
    }
}