public class MainWar {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println(" WAR TIKET COLDPLAY BARU SAJA DIMULAI! ");
        System.out.println("=========================================\n");

        // 1. Instansiasi SATU objek shared resource (Server Tiket)
        SistemTiket serverTiket = new SistemTiket();

        // 2. Instansiasi SATU objek Runnable (Task Bot) yang membawa referensi server tadi
        BotCalo botSerakah = new BotCalo(serverTiket);

        // 3. Ciptakan 3 objek Thread dengan mereferensikan bot yang sama, namun nama berbeda
        Thread botA = new Thread(botSerakah, "Bot A");
        Thread botB = new Thread(botSerakah, "Bot B");
        Thread botC = new Thread(botSerakah, "Bot C");

        // 4. Start ketiga thread tersebut secara berurutan untuk memicu perang paralel (.start())
        botA.start();
        botB.start();
        botC.start();
    }
}