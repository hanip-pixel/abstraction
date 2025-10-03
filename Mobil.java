class Mobil extends Kendaraan { //(Subclass)
    
    // WAJIB mengimplementasikan method abstrak dari Kendaraan
    @Override
    public void bergerak() {
        System.out.println("Mobil bergerak di darat.");
    }
    
    public void isiBensin() {
        System.out.println("Mengisi bensin.");
    }
}