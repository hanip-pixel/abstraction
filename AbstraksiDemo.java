public class AbstraksiDemo {
    public static void main(String[] args) {
        
        // 1. Abstract Class: Tidak bisa di-instantiate
        // Kendaraan k = new Kendaraan(); // ERROR!
        
        Mobil mobilSaya = new Mobil();
        mobilSaya.startEngine(); // Memanggil method konkret dari Abstract Class
        mobilSaya.bergerak();    // Memanggil implementasi method abstrak
        
        // Polimorfisme dengan Abstract Class
        Kendaraan k = mobilSaya;
        k.bergerak();
        
        System.out.println("--------------------");

        // 2. Interface
        Pesawat pesawatSaya = new Pesawat();
        pesawatSaya.takeOff();
        pesawatSaya.fly();
        System.out.println("Ketinggian maksimum: " + DapatTerbang.MAX_KETINGGIAN);
        
        // Polimorfisme dengan Interface
        DapatTerbang objekTerbang = pesawatSaya;
        objekTerbang.land();
    }
}