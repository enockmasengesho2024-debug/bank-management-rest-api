package com.example.bank.practice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankConcurrencyDemo {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        executor.submit(
                new BankNotificationTask("Checking")
        );

        executor.submit(
                new BankNotificationTask("Savings")
        );

        executor.shutdown();
    }
}

