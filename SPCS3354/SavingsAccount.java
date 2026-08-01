// Assignment 4 CS3354
// Created by: Dori Almanza
// Date: 07/31/2026

package SPCS3354;

import java.io.PrintWriter;

// SavingsAccount extends BankAccount and adds an interest rate.

// SavingsAccount
public class SavingsAccount extends BankAccount {

    // -interest: double
    private double interest;

    // +SavingsAccount()
    public SavingsAccount() {}

    // + SavingsAccount (String, int, double, double)
    public SavingsAccount(String owner, int number, double balance, double interest) {
        super(owner, number, balance);
        this.interest = interest;
    }

    // +printBankAccount():void
    @Override
    public void printBankAccount() {
        System.out.println(owner + "," + number + "," + balance + ",savings," + interest);
    }

    // +printBankAccount(PrintWriter pw):void
    public void printBankAccount(PrintWriter pw) {
        pw.println(owner + "," + number + "," + balance + ",savings," + interest);
    }
}
