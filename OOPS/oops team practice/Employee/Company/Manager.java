package Company;

public class Manager extends Employee {
    String department;
    double bonus;

    public Manager(String empName, int empId, double empSalary, String department, double bonus) {
        super(empId, empName, empSalary);
        this.department = department;
        this.bonus = bonus;
    }

    public void displayManagerDetails() {
        System.out.println("Department: " + department);
        System.out.println("Bonus: " + bonus);
    }
}
