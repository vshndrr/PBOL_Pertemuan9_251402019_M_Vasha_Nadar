// Mengimpor paket sound sampled untuk menghasilkan efek nada sintetis tanpa file audio eksternal
import javax.sound.sampled.*;

// Kelas utilitas untuk memainkan efek suara ringan saat pengguna berinteraksi dengan hewan
public class SoundUtil {

    // Menyimpan status aktif/nonaktif efek suara agar bisa diatur melalui menu klik kanan
    private static boolean aktif = true;

    // Mengubah status efek suara antara aktif dan nonaktif lalu mengembalikan status terbarunya
    public static boolean toggleAktif() {
        aktif = !aktif;
        return aktif;
    }

    // Mengembalikan status apakah efek suara sedang aktif
    public static boolean isAktif() {
        return aktif;
    }

    // Memainkan nada khas berdasarkan nama hewan secara asynchronous agar GUI tidak macet
    public static void mainkanSuaraHewan(String namaHewan) {
        if (!aktif) {
            return;
        }
        if ("Anjing".equals(namaHewan)) {
            mainkanRangkaianNada(new double[]{330.0, 260.0}, 95, 0.25);
        } else if ("Kucing".equals(namaHewan)) {
            mainkanRangkaianNada(new double[]{523.25, 659.25, 587.33}, 85, 0.22);
        } else if ("Hamster".equals(namaHewan)) {
            mainkanRangkaianNada(new double[]{880.0, 1046.5}, 65, 0.20);
        }
    }

    // Memainkan arpeggio ceria saat tombol "Sapa Mereka!" atau menu sapa semua dipicu
    public static void mainkanSuaraSemua() {
        if (!aktif) {
            return;
        }
        mainkanRangkaianNada(new double[]{523.25, 659.25, 783.99, 1046.5}, 80, 0.22);
    }

    // Menghasilkan gelombang sinus lembut per frekuensi pada thread daemon terpisah
    private static void mainkanRangkaianNada(double[] frekuensi, int durasiMs, double volume) {
        Thread audioThread = new Thread(new Runnable() {
            @Override
            public void run() {
                // Menentukan format audio PCM 16-bit mono dengan sample rate 44.1 kHz
                AudioFormat format = new AudioFormat(44100f, 16, 1, true, false);
                try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
                    line.open(format);
                    line.start();
                    // Mengirim sampel gelombang untuk setiap nada di dalam rangkaian
                    for (double hz : frekuensi) {
                        int jumlahSampel = (int) (44100 * (durasiMs / 1000.0));
                        byte[] buffer = new byte[jumlahSampel * 2];
                        for (int i = 0; i < jumlahSampel; i++) {
                            // Memberi amplop fade-in/fade-out agar suara tidak berbunyi klik di awal/akhir
                            double fade = Math.min(1.0, Math.min(i / 180.0, (jumlahSampel - i) / 250.0));
                            double sudut = 2.0 * Math.PI * i * hz / 44100.0;
                            short nilai = (short) (Math.sin(sudut) * 32767 * volume * fade);
                            buffer[i * 2] = (byte) (nilai & 0xFF);
                            buffer[i * 2 + 1] = (byte) ((nilai >> 8) & 0xFF);
                        }
                        line.write(buffer, 0, buffer.length);
                    }
                    line.drain();
                } catch (Exception ex) {
                    // Mengabaikan error audio jika perangkat tidak tersedia agar aplikasi tetap berjalan normal
                }
            }
        });
        // Menjadikan thread daemon agar tidak menahan proses keluar aplikasi
        audioThread.setDaemon(true);
        audioThread.start();
    }
}
