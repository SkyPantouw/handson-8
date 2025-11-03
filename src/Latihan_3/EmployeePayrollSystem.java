package Latihan_3;

public class EmployeePayrollSystem {
    public static void main(String[] args) {
        /*
         * ADVANCED PROJECT: Employee Payroll System
         *
         * Deskripsi: Sistem untuk menghitung gaji berbagai tipe karyawan
         * dengan aturan perhitungan yang berbeda-beda.
         */

        // ===== SETUP EMPLOYEE DATA =====
        System.out.println("=== EMPLOYEE PAYROLL SYSTEM ===\n");

        // Latihan 1: Create employees
        // - Buat FullTimeEmployee: "John", gajiPokok: 8000000, tunjangan: 2000000
        // - Buat PartTimeEmployee: "Sarah", upahPerJam: 50000, jamKerja: 120
        // - Buat ContractEmployee: "Mike", gajiKontrak: 15000000, durasi: 6 bulan
        FullTimeEmployee e1 = new FullTimeEmployee("John", "FT001", "HR", 8000000, 2000000);
        PartTimeEmployee e2 = new PartTimeEmployee("Sarah", "PT001", "Finance", 50000, 120);
        ContractEmployee e3 = new ContractEmployee("Mike", "CT001", "IT", 15000000, 6);
        System.out.println("3 employees created\n");

        // Ekspektasi Output:
        // 3 employees created

        // Latihan 2: Calculate salaries
        // - Calculate gaji untuk setiap employee
        // - Display salary details
        System.out.println("=== SALARY DETAILS ===");
        System.out.printf("%s (Full-Time): Rp %,d%n", e1.getName(), (int) e1.calculateSalary());
        System.out.printf("%s (Part-Time): Rp %,d%n", e2.getName(), (int) e2.calculateSalary());
        System.out.printf("%s (Contract): Rp %,d%n", e3.getName(), (int) e3.calculateSalary());

        // Ekspektasi Output:
        // John (Full-Time): Rp 10,000,000
        // Sarah (Part-Time): Rp 6,000,000
        // Mike (Contract): Rp 15,000,000

        // Latihan 3: Add bonus
        // - Full-time dapat bonus 10% dari gaji pokok
        // - Part-time dapat bonus tetap Rp 500,000
        // - Contract tidak dapat bonus
        // - Calculate total dengan bonus
        System.out.println("\n=== SALARY WITH BONUS ===");
        double totalJohn = e1.calculateSalary() + e1.calculateBonus();
        double totalSarah = e2.calculateSalary() + e2.calculateBonus();
        double totalMike = e3.calculateSalary() + e3.calculateBonus();

        System.out.printf("%s total dengan bonus: Rp %,d%n", e1.getName(), (int) totalJohn);
        System.out.printf("%s total dengan bonus: Rp %,d%n", e2.getName(), (int) totalSarah);
        System.out.printf("%s total dengan bonus: Rp %,d%n", e3.getName(), (int) totalMike);

        // Ekspektasi Output:
        // John total dengan bonus: Rp 10,800,000
        // Sarah total dengan bonus: Rp 6,500,000
        // Mike total dengan bonus: Rp 15,000,000

        // Latihan 4: Calculate total payroll
        // - Sum semua salary + bonus
        // - Display payroll summary
        System.out.println("\n=== TOTAL PAYROLL ===");
        double totalPayroll = totalJohn + totalSarah + totalMike;
        System.out.printf("Total Payroll: Rp %,d%n", (int) totalPayroll);

        // Ekspektasi Output:
        // Total Payroll: Rp 32,300,000

        // Latihan 5: Generate payslip
        // - Generate payslip detail untuk setiap employee
        // - Include: nama, tipe, gaji pokok, bonus, potongan, total
        System.out.println("\n=== PAYSLIPS ===");
        e1.generatePayslip();
        e2.generatePayslip();
        e3.generatePayslip();

        // Ekspektasi Output:
        // === PAYSLIP ===
        // Name: John
        // Type: Full-Time Employee
        // Base Salary: Rp 8,000,000
        // Allowance: Rp 2,000,000
        // Bonus: Rp 800,000
        // Total: Rp 10,800,000
    }
}

