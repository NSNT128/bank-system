import java.time.LocalDate;

public class Security extends Employee{
    //attributes
    private String securityLevel;
    private boolean hasWeapon;

    //Constructor
    public Security(String name, String id, int age, double salary, LocalDate hireDate, String level, boolean weapon) {
        super(name, id, age, salary, hireDate);
        this.securityLevel = level;
        this.hasWeapon = weapon;
    }


    //methods
    public void work() {
        System.out.println("Security officer " + employeeName + " is patrolling and monitoring the bank.");
    }

    public void checkEquipment() {
        System.out.println("Has weapon: " + (hasWeapon ? "Yes" : "No"));
    }

}
