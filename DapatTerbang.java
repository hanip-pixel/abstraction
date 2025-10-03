public interface DapatTerbang { //(Interface)
    
    // Semua method di interface secara implisit adalah public abstract (sebelum Java 8)
    void takeOff();
    void fly();
    void land();
    
    // Konstanta (implisit public static final)
    int MAX_KETINGGIAN = 10000;
}