/*
Program: WordCount.java Last Date of this Revision: 3/5/2024
Purpose: Mkaes a mock bank statement within a file
Author: Ajmal Khidri
School: CHHS
Course: Computer Programming 30


Screendump:
1. Deposit Penny
2. Deposit Nickel
3. Deposit Dime
4. Deposit Quarter
5. Withdraw
6. Exit
Enter your choice: 6
*/
package Mastery;

import java.io.*;
import java.text.NumberFormat;
import java.util.Scanner;

// Class to manage savings in a piggy bank
public class MySavings {

    // Method to load piggy bank data from file
    public static PiggyBank load() {
        File bankFile = new File("bank.ser");
        PiggyBank money = null;
        
        try {	
            // Check if the file exists
            if (bankFile.exists()) {
                /* read objects */
                FileInputStream in = new FileInputStream(bankFile);
                ObjectInputStream readBank = new ObjectInputStream(in);
                money = (PiggyBank) readBank.readObject();
                readBank.close();
            } else {
                // Initialize a new PiggyBank if the file doesn't exist
                money = new PiggyBank();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Bank file not found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading bank file.");
            System.err.println("IOException: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error loading bank data.");
            System.err.println("ClassNotFoundException: " + e.getMessage());
        }

        return money;
    }

    // Method to store piggy bank data to file
    public static void store(PiggyBank money) {
        File bankFile = new File("bank.ser");

        try {
            /* write objects */
            FileOutputStream out = new FileOutputStream(bankFile);
            ObjectOutputStream writeBank = new ObjectOutputStream(out);
            writeBank.writeObject(money);
            writeBank.close();
        } catch (FileNotFoundException e) {
            System.out.println("Bank file not found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error writing to bank file.");
            System.err.println("IOException: " + e.getMessage());
        }
    }

    // Main method to interact with the user
    public static void main(String[] args) {
        final double PENNY = 0.01;
        final double NICKEL = 0.05;
        final double DIME = 0.10;
        final double QUARTER = 0.25;
        PiggyBank myBank = null;
        Scanner input = new Scanner(System.in);
        int choice;
        double amount;

        NumberFormat moneyFormat = NumberFormat.getCurrencyInstance();

        /* load bank information if available */
        myBank = load();

        /* allow the user to add or remove money from bank */
        do {
            // Display menu options
            System.out.println("1. Deposit Penny");
            System.out.println("2. Deposit Nickel");
            System.out.println("3. Deposit Dime");
            System.out.println("4. Deposit Quarter");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                myBank.addCoin(PENNY);
            } else if (choice == 2) {
                myBank.addCoin(NICKEL);
            } else if (choice == 3) {
                myBank.addCoin(DIME);
            } else if (choice == 4) {
                myBank.addCoin(QUARTER);
            } else if (choice == 5) {
                // Withdraw money
                System.out.print("Enter amount to withdraw: ");
                amount = input.nextDouble();
                myBank.removeCoins(amount);
                System.out.println("Your balance: " + moneyFormat.format(myBank.giveTotal()));
            }
        } while (choice != 6);

        /* write bank information to a file */
        store(myBank);

        // Closing the scanner
        input.close();
    }
}

// Serializable class representing a PiggyBank
class PiggyBank implements Serializable {
    private static final long serialVersionUID = 1L;
    private double moneyInBank;

    // Constructor
    public PiggyBank() {
        moneyInBank = 0.0;
    }

    // Method to add coins to the piggy bank
    public void addCoin(double amount) {
        moneyInBank += amount;
    }

    // Method to get the total amount of money in the piggy bank
    public double giveTotal() {
        return moneyInBank;
    }

    // Method to remove coins from the piggy bank
    public void removeCoins(double amount) {
        if (amount <= moneyInBank) {
            moneyInBank -= amount;
            System.out.println("Coins removed successfully.");
        } else {
            System.out.println("Insufficient funds in the piggy bank.");
        }
    }
}
