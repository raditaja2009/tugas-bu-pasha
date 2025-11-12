public class KapalSelam extends KendaraanLaut {

    double kapasitasPenumpang;

    double jaraktempuh;

    String jenisMuatan;

    public KapalSelam(String nama, int TahunProduksi, String jenisPenggerak, double maxKedalaman, double kapasitasPenumpang,
            double jaraktempuh, String jenisMuatan) {
        super(nama, TahunProduksi);
        this.jenisPenggerak = jenisPenggerak;
        this.maxKedalaman = maxKedalaman;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.jaraktempuh = jaraktempuh;
        this.jenisMuatan = jenisMuatan;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Kapasitas Penumpang: " + kapasitasPenumpang);
        System.out.println("Jarak Tempuh: " + jaraktempuh + " km");
        System.out.println("Jenis Muatan: " + jenisMuatan);
    }

}