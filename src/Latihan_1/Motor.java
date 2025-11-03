package Latihan_1;

public class Motor extends Kendaraan {
    private String jenisMotor;
    private boolean hadRemCakram;

    public Motor(String merk, String warna, int tahunProduksi, String jenisMotor) {
        super(merk, warna, tahunProduksi);
        this.jenisMotor = jenisMotor;
        // default contoh: hadRemCakram true untuk sport
        this.hadRemCakram = "sport".equalsIgnoreCase(jenisMotor);
        System.out.println("Constructor Motor dipanggil");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jenis Motor: " + jenisMotor);
    }

    @Override
    public void klakson() {
        System.out.println("Tiiin tiiin! (suara motor)");
    }

    public void lakukanWheely() {
        System.out.println(merk + " melakukan wheelie!");
    }
}
