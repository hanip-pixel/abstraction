class Pesawat implements DapatTerbang { //(Class yang mengimplementasikan interface)
    
    // WAJIB mengimplementasikan semua method dari DapatTerbang
    @Override
    public void takeOff() {
        System.out.println("Pesawat lepas landas.");
    }
    
    @Override
    public void fly() {
        System.out.println("Pesawat terbang di ketinggian " + MAX_KETINGGIAN + " kaki.");
    }
    
    @Override
    public void land() {
        System.out.println("Pesawat mendarat.");
    }
}