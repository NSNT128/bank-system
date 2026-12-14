import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Account {
    //Attributes
    private String username;
    private String password;
    private double balance;
    private List<String> transactions;

    // Constructor that sets login credentials
    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    //Methods

    public void accountMenu(Scanner sc){
        while (true) {
            System.out.println("\n--- Account Menu ---");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Transaction History");
            System.out.println("5. Back to Main Menu");

            int accChoice = 0;
            try {
                accChoice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch (accChoice) {

                //Show balance choice
                case 1:
                    System.out.println("Current Balance: " + getBalance());
                    break;

                    //Deposit choice
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    try {
                        String input = sc.next().replace(',', '.'); //Convert comma to dot for decimals
                        double dep = Double.parseDouble(input);
                        deposit(dep);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Please enter a valid number.");
                        sc.nextLine(); // Clear eventual wrong input
                    }
                    break;

                    //Withdraw choice
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    try {
                        String input = sc.next().replace(',', '.'); //Convert comma to dot for decimals
                        double wit = Double.parseDouble(input);
                        withdraw(wit);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Please enter a valid number.");
                        sc.nextLine(); // Clear eventual wrong input
                    }
                    break;

                    //Show transaction history choice
                case 4:
                    printTransactions();
                    break;

                    //Logging out choice
                case 5:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // Method to validate login credentials
    public boolean login(String inputUsername, String inputPassword) {
        if (this.username == null || this.password == null) return false;
        return this.username.equals(inputUsername) && this.password.equals(inputPassword);
    }

    // Returns current account balance
    public double getBalance() {
        return balance;
    }

    // Adds funds to the account and records the transaction
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraws funds from the account and records the transaction
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactions.add("Withdrew: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    // Prints the transaction history
    public void printTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("--- Transaction History ---");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    //Method that calls the username
    public String getUsername() {
        return username;
    }
}
