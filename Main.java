// Mengimpor paket Swing untuk mengakses komponen GUI dan pengaturan Look and Feel
import javax.swing.*;

// Kelas utama sebagai titik masuk eksekusi aplikasi
public class Main {

    // Method main yang pertama kali dijalankan oleh JVM saat program dimulai
    public static void main(String[] args) {
        // Mengatur Look and Feel agar tampilan komponen mengikuti gaya sistem operasi pengguna
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Mengubah teks tombol konfirmasi default JOptionPane agar berbahasa Indonesia
            UIManager.put("OptionPane.yesButtonText", "Ya");
            UIManager.put("OptionPane.noButtonText", "Tidak");
        } catch (Exception ex) {
            // Membiarkan program tetap berjalan dengan tampilan bawaan Java jika gagal memuat tema OS
        }

        // Menjalankan pembuatan GUI di Event Dispatch Thread agar antarmuka aman dari masalah thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Membuat objek jendela utama GaleriHewan dan langsung menampilkannya ke layar
                new GaleriHewan().setVisible(true);
            }
        });
    }
}
