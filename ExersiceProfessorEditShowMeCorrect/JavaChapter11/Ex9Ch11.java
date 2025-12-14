/*
================================================================================================================
   Write an ATM machine program. First, define a class called Account that contains: 
   - Data fields: accountNo, name, balance and password.
   - Methods:  
       o login() that accepts an account number and a password to login, then returns True if the 
         login is successful, otherwise, returns False. 
       o displayBlance() that displays the user’s balance. 
       o widthraw() that asks the user to enter an amount to withdraw then update the Account.txt 
         file if the transaction is successful.  
       o deposit() that asks the user to enter an amount to deposit then updates the Account.txt file.  
         For the test program, store the data of five users in a file called Account.txt. When the program starts, 
         ask the user to enter an account number and a password to login. If login succeeded, display the 
             following menus: 
                a. Balance 
                b. Withdraw 
                c. Deposit 
                d. Exit the program
================================================================================================================
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Ex9Ch11 {
//==============================================================================================
    // method  initializes account data into Account.txt if it doesn't already exist.
    static void initializeAccounts() {
        File file = new File("Account.txt"); // Create a file object 
        if (!file.exists()) {// Check if the file already exists
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("1001,HourE,99800.0,hou2211\n");
                writer.write("1002,MengE,90000.0,meng3322\n");
                writer.write("1003,SengE,96000.0,seng4433\n");
                writer.write("1004,SeavE,90000.0,seav5544\n");
                writer.write("1005,PovE,304200.0,pov6655\n");
                System.out.println("Accounts initialized.");
            } catch (Exception e) {
                System.out.println("Error writing initial accounts.");
            }
        }
    }
//==============================================================================================
    static class Account {
//==============================================================================================
        // fild cell acc name balance password
        String accountNo;
        String name;
        double balance;
        String password;
//==============================================================================================
          // Constructor to initialize the Account object
        Account(String accountNo, String name, double balance, String password) {
            this.accountNo = accountNo;
            this.name = name;
            this.balance = balance;
            this.password = password;
        }
//==============================================================================================
        // Method to display current account balance
        void displayBalance() {
            System.out.printf("Your current balance is: $%.2f\n", balance);
        }
//==============================================================================================
        // Withdraw method: checks for enough balance, updates file if successful
        void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                updateAccountFile(); // update to file
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Insufficient balance or invalid amount.");
            }
        }
//==============================================================================================
        // Deposit method: adds amount and updates file
        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                updateAccountFile();// update to file
                System.out.println("Deposit successful.");
            } else {
                System.out.println("Invalid amount.");
            }
        }
//==============================================================================================
        // Updates this account's record in Account.txt
        void updateAccountFile() {
            File inputFile = new File("Account.txt");// original data file
            File tempFile = new File("tnp.txt");// temporary file for writing updated data
//==============================================================================================
            try (BufferedReader read = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter write = new BufferedWriter(new FileWriter(tempFile))) {
//==============================================================================================
                String line;
                while ((line = read.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts[0].equals(this.accountNo)) {
                        // Replace line with updated balance
                        line = this.accountNo + "," + this.name + "," + this.balance + "," + this.password;
                    }
                    write.write(line);//add the data to the file 
                    write.newLine();// the same \n
                }
                 // Replace old file with updated file
                if (inputFile.delete()) {
                    tempFile.renameTo(inputFile);
                }
            } catch (Exception e) {
                System.out.println("Error updating file.");
            }
        }
//==============================================================================================
    }
//==============================================================================================
   // Attempts to log in a user by checking account number and password
    static Account login(String accNo, String pw) {
        try (BufferedReader reader = new BufferedReader(new FileReader("Account.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
               if (parts.length == 4) {
                    String fileAccNo = parts[0].trim();
                    String fileName = parts[1].trim();
                    double fileBalance = Double.parseDouble(parts[2].trim());//converts string to a double
                    String filePassword = parts[3].trim();
                    // Compare user input with file values
                    if (fileAccNo.equals(accNo.trim()) && filePassword.equals(pw.trim())) {
                        return new Account(fileAccNo, fileName, fileBalance, filePassword);
                    }
                }
            }
//==============================================================================================
        } catch (Exception e) {
            System.out.println("Error: Reading File.");
        }
//==============================================================================================
       return null; // return null if login fails
    }
//==============================================================================================
    public static void main(String[] args) {
//==============================================================================================
        initializeAccounts();
//==============================================================================================
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        System.out.print("Enter password: ");
        String pas = scanner.nextLine();
//==============================================================================================
        Account account = login(accNo, pas); // Try to log in
        if (account == null) {
            System.out.println("Login failed! Invalid account number  or password.");
        }
        System.out.println("Welcome, " + account.name + "!");
//==============================================================================================
        while (true) {  // Menu loop
//==============================================================================================
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer
//==============================================================================================
            switch (choice) {
//==============================================================================================
                case 1:
                    account.displayBalance();// Show balance
                    break;
//==============================================================================================
                case 2:
//==============================================================================================
                    System.out.print("Enter amount to withdraw: ");
                    double wAmount = scanner.nextDouble();
                    scanner.nextLine(); 
                    account.withdraw(wAmount);// Withdraw money
                    break;
//==============================================================================================
                case 3:
//==============================================================================================
                    System.out.print("Enter amount to deposit: ");
                    double dAmount = scanner.nextDouble();
                    scanner.nextLine(); 
                    account.deposit(dAmount);// Deposit money
                    break;
//==============================================================================================
                case 4:
                    System.out.println("Thank you for using the ATM."); 
                default:
                    System.out.println("Invalid choice."); // Handle wrong input
            }
        }
    }
//==============================================================================================
}
