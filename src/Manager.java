import java.time.LocalDate;

public class Manager extends Employee{
    //attributes
    private String department;

    //Constructor
    public Manager(String name, String id, int age, double salary, LocalDate hireDate, String department) {
        super(name, id, age, salary, hireDate);
        this.department = department;
    }

    //methods
    public void work() {
        System.out.println("Manager " + employeeName + " is managing the department: " + department);
    }

    public void addEmployeeToBank(Bank bank, Employee emp) {
        bank.addEmployee(emp);
        System.out.println("Added employee: " + emp.employeeName);
    }
}
