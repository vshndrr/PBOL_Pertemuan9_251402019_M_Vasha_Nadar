
// Mengimpor paket AWT untuk pengolahan gambar, warna, dan rendering grafis
import java.awt.*;
// Mengimpor paket image untuk memanipulasi objek BufferedImage
import java.awt.image.*;
// Mengimpor paket io untuk membaca file gambar dan menangani error pembacaan
import java.io.*;
// Mengimpor ImageIO untuk memuat file gambar dari penyimpanan lokal
import javax.imageio.*;
// Mengimpor ImageIcon agar gambar dapat ditampilkan pada JLabel
import javax.swing.*;

// Kelas utilitas untuk menangani pemuatan gambar dan pembuatan ikon aplikasi
public class ImageUtil {

    // Memuat gambar dari file lalu mengubah ukurannya menjadi kotak sesuai ukuran
    // dan gak kepotong
    public static ImageIcon muatGambarSkala(String namaFile, int ukuran) {
        try {
            // Membuat referensi file berdasarkan nama file di direktori proyek
            File fileGambar = new File(namaFile);
            // Memastikan file benar benar ada sebelum dibaca agar program tidak error
            if (!fileGambar.exists() || !fileGambar.isFile()) {
                return null;
            }

            // Membaca data gambar dari file ke dalam BufferedImage
            BufferedImage gambarAsli = ImageIO.read(fileGambar);
            // Mengembalikan null jika format file tidak dikenali sebagai gambar
            if (gambarAsli == null) {
                return null;
            }

            // Menyiapkan kanvas baru dengan ukuran a x b dengan teknik interpolasi bikubik
            // agar hasil tajam
            BufferedImage gambarSkala = new BufferedImage(ukuran, ukuran, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = gambarSkala.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Menggambar ulang seluruh gambar asli agar pas ke ukuran target tanpa kepotong
            g2.drawImage(gambarAsli, 0, 0, ukuran, ukuran, null);
            // Melepaskan resource grafis setelah proses penskalaan selesai
            g2.dispose();

            // Membungkus gambar hasil skala ke dalam ImageIcon untuk dipasang di JLabel
            return new ImageIcon(gambarSkala);
        } catch (IOException ex) {
            // Mengembalikan null saat terjadi kegagalan baca file agar fallback abu-abu
            // ditampilkan
            return null;
        }
    }

    // Membuat ikon jendela berbentuk jejak kaki hewan secara terprogram sebagai
    // improvisasi tampilan
    public static Image buatIkonAplikasi() {
        // Membuat kanvas transparan berukuran 32x32 piksel untuk ikon frame
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = ikon.createGraphics();
        // Mengaktifkan anti-aliasing agar lengkungan ikon terlihat halus
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Menggambar lingkaran latar berwarna biru lembut
        g2.setColor(new Color(45, 115, 220));
        g2.fillOval(1, 1, 30, 30);

        // Menggambar bentuk telapak dan jari kaki hewan berwarna putih di tengah
        // lingkaran
        g2.setColor(Color.WHITE);
        g2.fillOval(10, 14, 12, 10);
        g2.fillOval(6, 9, 5, 6);
        g2.fillOval(13, 6, 6, 6);
        g2.fillOval(21, 9, 5, 6);

        // Melepaskan resource Graphics2D setelah selesai menggambar
        g2.dispose();
        return ikon;
    }
}
