public class TesterKendaraan {
    public static void main(String[] args) {
        
Kendaraan mobil = new Kendaraan("Toyota", 2020); 
mobil.displayInfo();

KendaraanDarat motor = new KendaraanDarat("Honda", 2019, 2, 180);
motor.displayInfo();

KendaraanLaut kapal = new KendaraanLaut("Titanic", 1912);
kapal.displayInfo();

Mobil sedan = new Mobil("Honda Civic", 2021, 4, 220, "Bensin", 150, 4);
sedan.displayInfo();
//String nama, int TahunProduksi, String jenisPenggerak, double maxKedalaman, Double kapasitasPenumpang,double jaraktempuh, String jenisMuatan
KapalSelam submarine = new KapalSelam ("Nautilus", 1863, "Screw Propeller", 5000, 500.0, 1000, "Penumpang");
submarine.displayInfo();

    }
}
