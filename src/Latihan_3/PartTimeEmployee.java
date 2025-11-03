package Latihan_3;

public class PartTimeEmployee extends Employee {
    private double upahPerJam;
    private int jamKerja;

    public PartTimeEmployee(String name, String employeeId, String department,
                            double upahPerJam, int jamKerja) {
        super(name, employeeId, department);
        this.upahPerJam = upahPerJam;
        this.jamKerja = jamKerja;
    }

    @Override
    public double calculateSalary() {
        return upahPerJam * jamKerja;
    }

    @Override
    public double calculateBonus() {
        return 500000;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Part-Time Employee ===");
        super.displayInfo();
        System.out.println("Upah per Jam: Rp " + (int) upahPerJam);
        System.out.println("Jam Kerja: " + jamKerja);
    }

    @Override
    public void generatePayslip() {
        System.out.println("\n=== PAYSLIP ===");
        System.out.println("Name: " + name);
        System.out.println("Type: Part-Time Employee");
        System.out.println("Base Salary: Rp " + (int) calculateSalary());
        System.out.println("Bonus: Rp " + (int) calculateBonus());
        System.out.println("Total: Rp " + (int) (calculateSalary() + calculateBonus()));
    }
}
