package Latihan_3;

public class FullTimeEmployee extends Employee {
    private double gajiPokok;
    private double tunjangan;

    public FullTimeEmployee(String name, String employeeId, String department,
                            double gajiPokok, double tunjangan) {
        super(name, employeeId, department);
        this.gajiPokok = gajiPokok;
        this.tunjangan = tunjangan;
    }

    @Override
    public double calculateSalary() {
        return gajiPokok + tunjangan;
    }

    @Override
    public double calculateBonus() {
        return gajiPokok * 0.10;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Full-Time Employee ===");
        super.displayInfo();
        System.out.println("Gaji Pokok: Rp " + (int) gajiPokok);
        System.out.println("Tunjangan: Rp " + (int) tunjangan);
    }

    @Override
    public void generatePayslip() {
        System.out.println("\n=== PAYSLIP ===");
        System.out.println("Name: " + name);
        System.out.println("Type: Full-Time Employee");
        System.out.println("Base Salary: Rp " + (int) gajiPokok);
        System.out.println("Allowance: Rp " + (int) tunjangan);
        System.out.println("Bonus: Rp " + (int) calculateBonus());
        System.out.println("Total: Rp " + (int) (calculateSalary() + calculateBonus()));
    }
}
