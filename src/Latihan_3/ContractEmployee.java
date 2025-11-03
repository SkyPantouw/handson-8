package Latihan_3;

public class ContractEmployee extends Employee {
    private double gajiKontrak;
    private int durasiKontrakBulan;

    public ContractEmployee(String name, String employeeId, String department,
                            double gajiKontrak, int durasiKontrakBulan) {
        super(name, employeeId, department);
        this.gajiKontrak = gajiKontrak;
        this.durasiKontrakBulan = durasiKontrakBulan;
    }

    @Override
    public double calculateSalary() {
        return gajiKontrak;
    }

    @Override
    public double calculateBonus() {
        return 0;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Contract Employee ===");
        super.displayInfo();
        System.out.println("Gaji Kontrak: Rp " + (int) gajiKontrak);
        System.out.println("Durasi Kontrak: " + durasiKontrakBulan + " bulan");
    }

    @Override
    public void generatePayslip() {
        System.out.println("\n=== PAYSLIP ===");
        System.out.println("Name: " + name);
        System.out.println("Type: Contract Employee");
        System.out.println("Contract Salary: Rp " + (int) gajiKontrak);
        System.out.println("Bonus: Rp " + (int) calculateBonus());
        System.out.println("Total: Rp " + (int) (calculateSalary() + calculateBonus()));
    }
}
