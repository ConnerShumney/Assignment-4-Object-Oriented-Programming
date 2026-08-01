// Assignment 4 CS3354
// Created by: Conner Shumney
// Date: 08/01/2026

package SPCS3354;

import java.util.Comparator;

// Create a class that implements Comparator<BankAccount> 
public class AccountNumberComparator implements Comparator<BankAccount>{

    @Override
    public int compare(BankAccount a1, BankAccount a2) {
        int compare1 = a1.getNumber();
        int compare2 = a2.getNumber();

        // The compare method must return  negative integer, zero, or 
        // positive when a1 is less than, or equal to, or greater than a2.
        if (compare1 < compare2) {
            return -1;
        }
        if (compare1 == compare2) {
            return 0;
        }
        return 1;
    
    }
}