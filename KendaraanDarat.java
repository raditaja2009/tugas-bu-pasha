public class KendaraanDarat extends Kendaraan {
    

    double jumlahroda;

double maxkecepatan;

    public KendaraanDarat(String nama, int TahunProduksi, double jumlahroda, double maxkecepatan) {
        super(nama, TahunProduksi);
        this.jumlahroda = jumlahroda;
        this.maxkecepatan = maxkecepatan;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("nama: " + nama);
        System.out.println("Jumlah Roda: " + jumlahroda);
        System.out.println("Maksimal Kecepatan: " + maxkecepatan + " km/h");
    }

}
