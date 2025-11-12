public class KendaraanLaut extends Kendaraan {

   
    
    String jenisPenggerak;

    double maxKedalaman;

   public KendaraanLaut(String nama, int TahunProduksi) {
        super(nama, TahunProduksi);
this.jenisPenggerak = jenisPenggerak;
        this.maxKedalaman = maxKedalaman;
    }


public void displayInfo() {
        super.displayInfo();
        System.out.println("Jenis Penggerak: " + jenisPenggerak);
        System.out.println("Maksimal Kedalaman: " + maxKedalaman + " meter");
    }


}
