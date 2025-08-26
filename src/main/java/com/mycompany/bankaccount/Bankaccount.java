/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankaccount;

import java.util.ArrayList;
import java.util.List;

public class Bankaccount {
    private String name;
    private double balance = 0;
    private List<TransactionRecord> history = new ArrayList<>();

    public Bankaccount(String name) {
        this.name = name;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Deposit must be positive.");
            return;
        }
        balance += amount;
        history.add(new TransactionRecord("Deposit", amount));
        System.out.println("✅ Deposited $" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdraw amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Not enough balance.");
            return;
        }
        balance -= amount;
        history.add(new TransactionRecord("Withdraw", amount));
        System.out.println("✅ Withdrawn $" + amount);
    }

    public void showInfo() {
        System.out.println("--- Account Info ---");
        System.out.println("Name: " + name);
        System.out.printf("Balance: $%.2f%n", balance);
        System.out.println("Transactions:");
        if (history.isEmpty()) {
            System.out.println(" (No transactions yet)");
        } else {
            for (TransactionRecord t : history) {
                System.out.println(" - " + t);
            }
        }
    }

    public double getBalance() {
        return balance;
    }
}
