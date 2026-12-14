import java.util.ArrayList;
import java.time.LocalDateTime;

public class Bank {
    //attributes
    public String bankName = "Bank of Noah";
    public String bankLocation= "Exempelgatan 1, 111 11, Stockholm, Sweden";
    public String contact= "0701740605";
    ArrayList employees = new ArrayList();
    public LocalDateTime establishedDate;

    //methods

    //Iterates the employee list
    private void showEmployees(){
        for (int i = 0; i < employees.size(); i++) {
            Employee employee = (Employee) employees.get(i);
        }
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    private void promoteEmployee(String employeeID){

    }

    private void changeSalary(double employeeSalary, String employeeID){

    }
}
