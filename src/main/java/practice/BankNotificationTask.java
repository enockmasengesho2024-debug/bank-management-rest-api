package com.example.bank.practice;

public class BankNotificationTask implements Runnable{
    private final String accountType;

    public BankNotificationTask(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public void run() {
        System.out.println("Processing " + accountType + "notification on" +
                Thread.currentThread().getName()
        );
    }
}