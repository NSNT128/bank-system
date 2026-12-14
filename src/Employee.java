import java.time.LocalDate;

public abstract class Employee {
    //attributes
    protected String employeeName;
    protected String employeeID;
    protected int employeeAge;
    protected double employeeSalary;
    protected LocalDate hireDate;

    //methods

    //Constructor for employee
    public Employee(String name, String id, int age, double salary, LocalDate hireDate) {
        this.employeeName = name;
        this.employeeID = id;
        this.employeeAge = age;
        this.employeeSalary = salary;
        this.hireDate = hireDate;
    }

    public abstract void work();

    //method to claim employee name id and role
    public void displayInfo() {
        System.out.println("Name: " + employeeName + ", ID: " + employeeID + ", Role: " + this.getClass().getSimpleName());
    }
}
