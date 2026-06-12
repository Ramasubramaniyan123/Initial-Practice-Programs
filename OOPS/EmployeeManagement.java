public class EmployeeManagement {
    public static void main(String[] args) {
        Manager m = new Manager("Ramasubramaniyan", 101, 75000.0, "Sales", 5000.0);
        m.displayEmployeeDetails();
        m.displayManagerDetails();
    }
}

class Employee {
    String empName;
    int empId;
    double empSalary;

    Employee(int empId, String empName, double empSalary) {
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + empSalary);
    }
}

class Manager extends Employee {
    String department;
    double bonus;

    Manager(String empName, int empId, double empSalary, String department, double bonus) {
        super(empId, empName, empSalary);
        this.department = department;
        this.bonus = bonus;
    }

    void displayManagerDetails() {
        System.out.println("Department: " + department);
        System.out.println("Bonus: " + bonus);
    }
    
}