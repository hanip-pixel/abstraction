public abstract class Kendaraan { //(Abstract Class)
    
    // Method konkret (memiliki implementasi)
    public void startEngine() {
        System.out.println("Mesin dihidupkan.");
    }
    
    // Method abstrak (tidak memiliki implementasi)
    public abstract void bergerak();
    
    // Abstract class dapat memiliki constructor
    public Kendaraan() {
        System.out.println("Objek Kendaraan dibuat (tidak langsung).");
    }
}