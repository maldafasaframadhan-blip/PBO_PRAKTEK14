public class SistemTiket {
    // Variabel global internal server tiket
    private int tiketTersedia = 10;

    // /////////////////////////////////////////////////////////////////////////////////////
    // ALASAN MENGGUNAKAN KEYWORD SYNCHRONIZED:
    // Keyword 'synchronized' bertindak sebagai gembok (lock) pada metode ini. 
    // Tanpa kata kunci ini, ribuan Bot Calo (Thread) dapat mengecek kondisi (tiketTersedia >= jumlah) 
    // secara bersamaan sebelum ada thread yang sempat mengurangi jumlah tiket. 
    // Akibatnya, server akan mengalami Overbooked (Race Condition) di mana tiket bernilai minus.
    // Dengan 'synchronized', hanya ada SATU thread yang boleh masuk ke dalam metode ini pada satu waktu,
    // sementara thread lain dipaksa mengantre di luar sampai proses pemesanan thread pertama selesai.
    // /////////////////////////////////////////////////////////////////////////////////////
    public synchronized void beliTiket(int jumlah, String namaBot) {
        System.out.println("[" + namaBot + "] sedang memeriksa ketersediaan tiket...");
        
        // Logika pengecekan stok tiket
        if (this.tiketTersedia >= jumlah) {
            try {
                // Simulasi delay/loading server saat memproses pembayaran
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println("Proses interupsi server: " + e.getMessage());
            }
            
            // Pengurangan tiket setelah loading berhasil
            this.tiketTersedia -= jumlah;
            System.out.println("🟢 BERHASIL! " + namaBot + " membeli " + jumlah + " tiket.");
            System.out.println("   [Sisa Tiket di Server: " + this.tiketTersedia + "]\n");
        } else {
            // Penolakan transaksi jika tiket tidak mencukupi
            System.out.println("🔴 GAGAL! " + namaBot + " ingin beli " + jumlah + " tiket, tetapi sisa tiket tinggal " + this.tiketTersedia + ".\n");
        }
    }
}