// Assignment 4 CS3354
// Created by: Dori Almanza
// Date: 07/31/2026

package SPCS3354;

import java.io.PrintWriter;

 // Abstract base class for all bank accounts.
 // Stores owner name, account number, and balance.
 
// BankAccount 
public abstract class BankAccount {

    // -owner: String
    protected String owner;

    // -number: int
    protected int number;

    // -balance: double
    protected double balance;

    // +BankAccount()
    public BankAccount() {}

    // +BankAccount(String, int, double)
    public BankAccount(String owner, int number, double balance) {
        this.owner = owner;
        this.number = number;
        this.balance = balance;
    }

    // +getNumber():int
    public int getNumber() {
        return number;
    }

    // +printBankAccount(PrintWriterpw):void
    public void printBankAccount() {
        System.out.println(owner + "," + number + "," + balance);
    }

    // +printBankAccount():void
    public void printBankAccount(PrintWriter pw) {
        pw.println(owner + "," + number + "," + balance);
    }
}
