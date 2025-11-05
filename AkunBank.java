
package Latihan3;

// Kelas induk (superclass)
class AkunBank {
    private String nomorRekening;      // Hanya bisa diakses di dalam class AkunBank
    protected double saldo;            // Bisa diakses di subclass
    public String namaPemilik;         // Bisa diakses di mana saja

    // Konstruktor
    public AkunBank(String namaPemilik, String nomorRekening, double saldo) {
        this.namaPemilik = namaPemilik;
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    // Method public bisa diakses di mana saja
    public void tampilkanInfo() {
        System.out.println("Nama Pemilik: " + namaPemilik);
        System.out.println("Nomor Rekening: " + nomorRekening);
        System.out.println("Saldo: " + saldo);
    }

    // Method protected bisa diakses oleh subclass
    protected void setor(double jumlah) {
        saldo += jumlah;
        System.out.println("Setor: " + jumlah + " | Saldo baru: " + saldo);
    }

    // Method private hanya bisa diakses dalam class ini saja
    private void rahasiaBank() {
        System.out.println("Ini informasi rahasia bank.");
    }

    // Method public yang memanggil method private (boleh)
    public void tampilkanRahasia() {
        rahasiaBank(); // bisa dipanggil di sini
    }
}

// Subclass (pewaris)
class RekeningTabungan extends AkunBank {
    private double bunga;

    public RekeningTabungan(String nama, String noRek, double saldo, double bunga) {
        super(nama, noRek, saldo);
        this.bunga = bunga;
    }

    public void hitungBunga() {
        // saldo bisa diakses karena protected
        double hasilBunga = saldo * bunga;
        System.out.println("Bunga yang didapat: " + hasilBunga);
    }

    public void tambahSaldo(double jumlah) {
        // Method protected dari superclass bisa dipanggil
        setor(jumlah);
    }

    public void cobaAkses() {
        // namaPemilik → public (bisa diakses)
        System.out.println("Nama Pemilik: " + namaPemilik);

        // saldo → protected (bisa diakses)
        System.out.println("Saldo saat ini: " + saldo);

        // nomorRekening → private (tidak bisa diakses langsung)
        // System.out.println(nomorRekening);  // ❌ Error: nomorRekening memiliki access modifier private
    }
}

// Kelas utama
public class Main {
    public static void main(String[] args) {
        RekeningTabungan tabungan = new RekeningTabungan("Cindy", "123456", 1000000, 0.05);

        System.out.println("=== Informasi Awal ===");
        tabungan.tampilkanInfo();        // public method
        tabungan.hitungBunga();          // akses protected dari subclass
        tabungan.tambahSaldo(500000);    // panggil method protected dari superclass
        tabungan.cobaAkses();            // lihat efek akses modifier

        // tabungan.nomorRekening; // ❌ Tidak bisa (private)
        System.out.println("Nama (public): " + tabungan.namaPemilik); // ✅ Bisa diakses langsung
    }
}
