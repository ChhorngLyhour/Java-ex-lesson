import java.util.HashMap;
import java.util.Scanner;
   // field
class Account {
    int accountNo;
    String name;
    double balance;
    String password;
   // method
   // constructor -> special method that is called when an object is created
    Account(int accountNo, String name, double balance, String password) {
        this.accountNo = accountNo; //refers to the current object.
        this.name = name;
        this.balance = balance;
        this.password = password;
    }

    void display_balance() {
        System.out.println("Current balance: $" + balance);
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance -= amount;
            System.out.println("Withdraw successful. New balance: $" + balance);
        }
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Must be greater than 0.");
        } else {
            balance += amount;
            System.out.println("Deposit successful. New balance: $" + balance);
        }
    }
}

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create 5 accounts and store them in a HashMap
        HashMap<Integer, Account> accounts = new HashMap<>();
        accounts.put(1001, new Account(1001, "Alice", 5000, "pass123"));
        accounts.put(1002, new Account(1002, "Bob", 3000, "bob321"));
        accounts.put(1003, new Account(1003, "Charlie", 7000, "charlie"));
        accounts.put(1004, new Account(1004, "David", 10000, "david007"));
        accounts.put(1005, new Account(1005, "Eve", 6000, "evepass"));

       Account currentAccount;

        // Login loop
        while (true) {
            System.out.print("Enter account number: ");
            int accNo = scanner.nextInt();
            System.out.print("Enter password: ");
            String pass = scanner.next();

            if (accounts.containsKey(accNo)) {
                Account acc = accounts.get(accNo);
                if (acc.password.equals(pass)) {
                    currentAccount = acc;
                    System.out.println("Login successful. Welcome, " + acc.name + "!");
                    break;
                } else {
                    System.out.println("Incorrect password. Try again.");
                }
            } else {
                System.out.println("Account not found. Try again.");
            }
        }

        // Menu iterate
      while (true) {
         System.out.println("\nATM Menu:");
         System.out.println("a. Balance");
         System.out.println("b. Withdraw");
         System.out.println("c. Deposit");
         System.out.println("d. Exit");
         System.out.print("Choose an option (a/b/c/d): ");
           char choice = scanner.next().charAt(0); // Read character

           switch (Character.toLowerCase(choice)) { // Handle uppercase input too
               case 'a':
                 currentAccount.display_balance();
                  break;
                case 'b':
                 System.out.print("Enter amount to withdraw: ");
                   double withdrawAmount = scanner.nextDouble();
                currentAccount.withdraw(withdrawAmount);
                 break;
                case 'c':
            System.out.print("Enter amount to deposit: ");
            double depositAmount = scanner.nextDouble();
            currentAccount.deposit(depositAmount);
            break;
        case 'd':
            System.out.println("Thank you for using the ATM. Goodbye!");
            return; // Exit the program
        default:
            System.out.println("Invalid option. Try again.");
    }
  }
 }
}

