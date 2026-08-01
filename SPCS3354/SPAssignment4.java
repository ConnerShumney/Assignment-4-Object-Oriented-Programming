// Assignment 4 CS3354
// Created by: Conner Shumney
// Date: 08/01/2026

package SPCS3354;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SPAssignment4 {
    public static void main(String[] args){

        // If program runs a incorrect number of arguments, prints message.
        if (args.length != 2) {
            System.out.println("Usage: SPCS3354.SPAssignment4 input_file output_file");
            System.exit(1);
        }
    
    String inputFile = args[0];
    String outputFile = args[1];

    //Stores all accounts in an ArrayList of BankAccount objects.
    ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();

    try {
        Scanner sc = new Scanner(new FileReader (inputFile));

        while (sc.hasNextLine()) {

            // Split at each comma and store in array.
            String line = sc.nextLine();

            String[] fields = line.split(",");

            // Must have 5 fields, or invalid.
            if (fields.length != 5) {
                System.out.println("Invalid input: " + line);
            } else  {
                try {
                    String owner = fields[0];

                    // Declare variables for account number, balance, and type.
                    int number = Integer.parseInt(fields[1]);
                    double balance = Double.parseDouble(fields[2]);
                    String type = fields[3];

                    // This block checks the type of account and creates the proper object, then adds to array.
                    if (type.equals("checking")) {
                        int limit = Integer.parseInt(fields[4]);
                        accounts.add(new CheckingAccount (owner, number, balance, limit));

                    } else if (type.equals("savings")){
                        double interest = Double.parseDouble(fields[4]);
                        accounts.add(new SavingsAccount(owner, number, balance, interest));
                    } else {
                        System.out.println("Invalid input: " + line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input: " + line);
                }

                    
                }
            }

            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Can not open input file: " + inputFile);
            System.exit(1);
        }
    

    //Sort accounts in ascending order by account number using the AccountNumberComparator class.
    AccountNumberComparator ancomp = new AccountNumberComparator();
    Collections.sort(accounts, ancomp);

    PrintWriter out = null;

    // Write the sorted accounts into the output file.
    try { 
        out = new PrintWriter(new FileWriter(outputFile));

        for (BankAccount account : accounts) {
            account.printBankAccount(out);
        }

        System.out.println("Bye!");

    } catch (IOException e) {
        System.out.println("Error writing output file: " + outputFile);

    } finally {
        if (out != null) {
            out.close();
        }
    }
    }
}