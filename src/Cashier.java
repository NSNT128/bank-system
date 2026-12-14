import java.time.LocalDate;

public class Cashier extends Employee{
    //attributes
    private double cashBalance;

    //Constructor
    public Cashier(String name, String id, int age, double salary, LocalDate hireDate) {
        super(name, id, age, salary, hireDate);
        this.cashBalance = 0.0;
    }


    //methods
    public void work() {
        System.out.println("Cashier " + employeeName + " is helping customers with deposits and withdrawals.");
    }

    public void handleTransaction(double amount) {
        cashBalance += amount;
        System.out.println("Handled transaction of: " + amount);
    }
}
