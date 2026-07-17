// Wajib mengimplementasikan interface Runnable
public class BotCalo implements Runnable {
    // Atribut shared object yang ditargetkan oleh Bot
    private SistemTiket sistemTarget;

    // Constructor untuk menginjeksi server target yang sama
    public BotCalo(SistemTiket sistemTarget) {
        this.sistemTarget = sistemTarget;
    }

    // Override method run() sebagai aksi eksekusi bot ketika thread dinyalakan
    @Override
    public void run() {
        // Setiap bot bertindak serakah dengan mencoba membeli 4 tiket sekaligus
        sistemTarget.beliTiket(4, Thread.currentThread().getName());
    }
}