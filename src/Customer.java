import java.util.ArrayList;
import java.util.List;

public class Customer {
    //Attributes
    private String name;
    private int age;
    private String location;
    //Composition between account and customer
    private List<Account> accounts;

    //Methods

    //Constructor
    public Customer(String name, int age, String location) {
        this.name = name;
        this.age = age;
        this.location = location;
        this.accounts = new ArrayList<>();
    }

    //Opens an account taking in username, password and storing it in accounts list
    public void openAccount(String username, String password) {
        Account newAccount = new Account(username, password);
        accounts.add(newAccount);
        System.out.println("Account created for " + name);
    }
    //Deletes account and erases the whole account List based on username match
    public void closeAccount(String username) {
        accounts.removeIf(acc -> acc.getUsername().equals(username));
        System.out.println("Account closed for " + name);
    }
    //Login to account requiring username and password
    public Account login(String username, String password) {
        for (Account acc : accounts) {
            if (acc.login(username, password)) {
                return acc;
            }
        }
        return null;
    }

    //Method to show accounts that are stored in a list
    public List<Account> getAccounts() {
        return accounts;
    }
}
