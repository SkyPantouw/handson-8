package Latihan_3;

public class Employee {
    protected String name;
    protected String employeeId;
    protected String department;

    public Employee(String name, String employeeId, String department) {
        this.name = name;
        this.employeeId = employeeId;
        this.department = department;
    }

    public double calculateSalary() {
        return 0;
    }

    public double calculateBonus() {
        return 0;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
    }

    public void generatePayslip() {
        System.out.println("\n=== PAYSLIP ===");
        displayInfo();
        System.out.println("Base Salary: Rp " + (int) calculateSalary());
        System.out.println("Bonus: Rp " + (int) calculateBonus());
        System.out.println("Total: Rp " + (int) (calculateSalary() + calculateBonus()));
    }

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }
}
