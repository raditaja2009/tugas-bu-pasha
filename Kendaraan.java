public class Kendaraan {
    String nama;
    int TahunProduksi;


//constuctor
    public Kendaraan(String nama, int TahunProduksi) {
        this.nama = nama;
        this.TahunProduksi = TahunProduksi;
 
    }

    public void displayInfo() {
        System.out.println("Nama Kendaraan: " + nama);
        System.out.println("Tahun Produksi: " + TahunProduksi);
    }

       

}
