public class Mobil extends KendaraanDarat {
    
    String JenisbahanBakar;

    int kecepatan;

    int JumlahPintu;

    public Mobil(String nama, int TahunProduksi, double jumlahroda, double maxkecepatan, String JenisbahanBakar, int kecepatan, int JumlahPintu) {
        super(nama, TahunProduksi, jumlahroda, maxkecepatan);
        this.JenisbahanBakar = JenisbahanBakar;
        this.kecepatan = kecepatan;
        this.JumlahPintu = JumlahPintu;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jenis Bahan Bakar: " + JenisbahanBakar);
        System.out.println("Kecepatan: " + kecepatan + " km/h");
        System.out.println("Jumlah Pintu: " + JumlahPintu);
    }
}
