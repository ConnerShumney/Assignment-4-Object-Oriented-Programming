// Assignment 4 CS3354
// Created by: Dori Almanza
// Date: 07/31/2026

package SPCS3354;

import java.io.PrintWriter;

// CheckingAccount extends BankAccount and adds a check limit.

// CheckingAccount
public class CheckingAccount extends BankAccount {

    // -checkLimit: int
    private int checkLimit;

    // +CheckingAccount()
    public CheckingAccount() {}

    // +CheckingAccount (String, int, double,int)
    public CheckingAccount(String owner, int number, double balance, int checkLimit) {
        super(owner, number, balance);
        this.checkLimit = checkLimit;
    }

    // +printBankAccount():void
    @Override
    public void printBankAccount() {
        System.out.println(owner + "," + number + "," + balance + ",checking," + checkLimit);
    }

    // +printBankAccount(PrintWriterpw):void
    @Override
    public void printBankAccount(PrintWriter pw) {
        pw.println(owner + "," + number + "," + balance + ",checking," + checkLimit);
    }
}
