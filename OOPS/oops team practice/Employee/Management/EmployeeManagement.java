package management;

import Company.Manager; 

public class EmployeeManagement {
    public static void main(String[] args) {
        Manager m = new Manager("Ramasubramaniyan", 101, 75000.0, "Sales", 5000.0);
        m.displayEmployeeDetails();
        m.displayManagerDetails();
    }
}
