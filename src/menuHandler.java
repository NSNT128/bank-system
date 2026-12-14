import java.util.Scanner;

public class menuHandler {
    //Handles the whole Main UI to the bank containing bank menu and account menu
    private Account myAccount = null;

    public void showMainMenu(Scanner sc) {
        // Main UI
        while (true) {
            System.out.println("Welcome to Bank of Noah. What would you like to do?");
            Utility.wait(1000);
            System.out.println("1. Create a new account");
            System.out.println("2. Close account");
            System.out.println("3. Log into Bank Account");
            System.out.println("4. Contact");
            System.out.println("5. Exit");

            // Handles user input errors using try-catch
            int choice = 0;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number between 1-5.");
                sc.nextLine(); // Clears invalid input
                continue; // Returns to the start of the loop
            }

            switch (choice) {
                case 1:
                    sc.nextLine(); // Clears input in case
                    // Prompts user to create login credentials
                    System.out.println("Enter a username for your account:");
                    String username = sc.nextLine();

                    System.out.println("Enter a password for your account:");
                    String password = sc.nextLine();

                    // Creates an Account object with credentials
                    myAccount = new Account(username, password);
                    System.out.println("Your account has been created");
                    break;

                case 2:
                    // If an account exists, delete it
                    if (myAccount != null) {
                        myAccount = null;
                        System.out.println("Your account has been closed");
                    } else {
                        System.out.println("Could not find an account to close");
                    }
                    break;

                case 3:
                    // Checks if account exists before login
                    if (myAccount != null) {
                        sc.nextLine(); // Clears buffer
                        System.out.println("Enter your username to login:");
                        String inputUsername = sc.nextLine();
                        System.out.println("Enter your password to login:");
                        String inputPassword = sc.nextLine();

                        // Validates login credentials
                        if (myAccount.login(inputUsername, inputPassword)) {
                            System.out.println("Login successful!");
                            Utility.wait(2000);
                            System.out.println("Logged in to your account.");
                            Utility.wait(1000);

                            //Calls the accountMenu method from the account class
                            myAccount.accountMenu(sc);

                        } else {
                            System.out.println("Invalid login. Try again.");
                        }
                    } else {
                        System.out.println("No account found. Please create one first.");
                    }
                    break;

                case 4:
                    Bank bank = new Bank();
                    System.out.println("Our contact info is:");
                    System.out.println("BankName: " + bank.bankName);
                    System.out.println("BankLocation: " + bank.bankLocation);
                    System.out.println("BankNumber: " + bank.contact);
                    break;

                case 5:
                    System.out.println("Thank you for using Bank of Noah. Goodbye!");
                    sc.close();
                    return; // Exits the program

                default:
                    System.out.println("Invalid choice! Please enter a number between 1-5 and try again!");
            }
        }
    }
}
