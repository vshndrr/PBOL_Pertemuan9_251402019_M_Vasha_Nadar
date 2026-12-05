// Mengimpor paket io untuk memeriksa keberadaan file audio .wav opsional di folder proyek
import java.io.*;
// Mengimpor paket sound sampled untuk memutar file .wav atau menghasilkan suara hewan sintetis
import javax.sound.sampled.*;

// Kelas utilitas untuk memainkan suara hewan (memakai file .wav jika ada, atau sintesis realistis jika tidak)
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

    // Memainkan suara khas hewan secara asynchronous agar antarmuka GUI tetap responsif
    public static void mainkanSuaraHewan(String namaHewan) {
        if (!aktif) {
            return;
        }
        Thread audioThread = new Thread(new Runnable() {
            @Override
            public void run() {
                String fileWav = tentukanFileWav(namaHewan);
                // Memutar file .wav asli terlebih dahulu jika tersedia di folder proyek
                if (fileWav != null && mainkanFileWav(fileWav)) {
                    return;
                }
                // Memainkan sintesis suara khas hewan jika file .wav tidak ditemukan
                if ("Anjing".equals(namaHewan)) {
                    mainkanGonggonganAnjing();
                } else if ("Kucing".equals(namaHewan)) {
                    mainkanMeongKucing();
                } else if ("Hamster".equals(namaHewan)) {
                    mainkanCicitHamster();
                }
            }
        });
        audioThread.setDaemon(true);
        audioThread.start();
    }

    // Memainkan arpeggio ceria saat seluruh hewan disapa bersamaan
    public static void mainkanSuaraSemua() {
        if (!aktif) {
            return;
        }
        Thread audioThread = new Thread(new Runnable() {
            @Override
            public void run() {
                double[] nada = {523.25, 659.25, 783.99, 1046.5};
                AudioFormat format = new AudioFormat(44100f, 16, 1, true, false);
                try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
                    line.open(format);
                    line.start();
                    for (double hz : nada) {
                        tulisNada(line, hz, hz, 85, 0.22, false);
                    }
                    line.drain();
                } catch (Exception ex) {
                    // Mengabaikan error audio jika perangkat suara tidak tersedia
                }
            }
        });
        audioThread.setDaemon(true);
        audioThread.start();
    }

    // Memetakan nama hewan ke nama file .wav opsional di folder proyek
    private static String tentukanFileWav(String namaHewan) {
        if ("Anjing".equals(namaHewan)) {
            return "dog.wav";
        } else if ("Kucing".equals(namaHewan)) {
            return "cat.wav";
        } else if ("Hamster".equals(namaHewan)) {
            return "hamster.wav";
        }
        return null;
    }

    // Mencoba memutar file .wav lokal dan mengembalikan true jika berhasil
    private static boolean mainkanFileWav(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        try (AudioInputStream stream = AudioSystem.getAudioInputStream(file)) {
            Clip clip = AudioSystem.getClip();
            clip.open(stream);
            clip.start();
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    // Mensintesis dua gonggongan pendek dengan pitch menurun dan sedikit tekstur suara napas
    private static void mainkanGonggonganAnjing() {
        AudioFormat format = new AudioFormat(44100f, 16, 1, true, false);
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();
            tulisNada(line, 430, 145, 135, 0.34, true);
            tulisJeda(line, 95);
            tulisNada(line, 460, 130, 155, 0.36, true);
            line.drain();
        } catch (Exception ex) {
        }
    }

    // Mensintesis suara meong dengan kontur nada naik lalu turun disertai vibrato lembut
    private static void mainkanMeongKucing() {
        AudioFormat format = new AudioFormat(44100f, 16, 1, true, false);
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();
            tulisMeong(line, 420);
            tulisJeda(line, 80);
            tulisMeong(line, 360);
            line.drain();
        } catch (Exception ex) {
        }
    }

    // Mensintesis tiga cicit cepat bernada tinggi khas hamster
    private static void mainkanCicitHamster() {
        AudioFormat format = new AudioFormat(44100f, 16, 1, true, false);
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();
            tulisNada(line, 2300, 3100, 55, 0.22, false);
            tulisJeda(line, 45);
            tulisNada(line, 2500, 3300, 55, 0.22, false);
            tulisJeda(line, 45);
            tulisNada(line, 2400, 2000, 75, 0.20, false);
            line.drain();
        } catch (Exception ex) {
        }
    }

    // Menghasilkan gelombang suara dengan transisi frekuensi dari awal ke akhir
    private static void tulisNada(SourceDataLine line, double fAwal, double fAkhir, int durasiMs, double volume, boolean kasar) {
        int jumlahSampel = (int) (44100 * (durasiMs / 1000.0));
        byte[] buffer = new byte[jumlahSampel * 2];
        double fase = 0;
        for (int i = 0; i < jumlahSampel; i++) {
            double t = (double) i / jumlahSampel;
            double hz = fAwal + (fAkhir - fAwal) * t;
            fase += 2.0 * Math.PI * hz / 44100.0;
            // Membentuk amplop suara agar serangan cepat dan akhir meredup alami
            double amplop = Math.min(1.0, i / 220.0) * (1.0 - Math.pow(t, 1.8));
            double gelombang = Math.sin(fase) + 0.45 * Math.sin(2.0 * fase) + 0.2 * Math.sin(3.0 * fase);
            if (kasar) {
                // Menambahkan sedikit komponen noise agar terdengar lebih mirip gonggongan
                gelombang += (Math.random() * 2.0 - 1.0) * 0.28 * (1.0 - t);
            }
            short nilai = (short) Math.max(-32767, Math.min(32767, gelombang * 16000 * volume * amplop));
            buffer[i * 2] = (byte) (nilai & 0xFF);
            buffer[i * 2 + 1] = (byte) ((nilai >> 8) & 0xFF);
        }
        line.write(buffer, 0, buffer.length);
    }

    // Menghasilkan satu suku kata meong dengan kurva naik-turun dan harmonik vokal
    private static void tulisMeong(SourceDataLine line, int durasiMs) {
        int jumlahSampel = (int) (44100 * (durasiMs / 1000.0));
        byte[] buffer = new byte[jumlahSampel * 2];
        double fase = 0;
        for (int i = 0; i < jumlahSampel; i++) {
            double t = (double) i / jumlahSampel;
            // Menaikkan nada di awal lalu menurunkannya perlahan seperti bunyi "me-ow"
            double kurva = Math.sin(Math.PI * Math.pow(t, 0.75));
            double vibrato = Math.sin(2.0 * Math.PI * 6.5 * (i / 44100.0)) * 14.0;
            double hz = 410.0 + 340.0 * kurva + vibrato;
            fase += 2.0 * Math.PI * hz / 44100.0;
            double amplop = Math.min(1.0, i / 500.0) * Math.min(1.0, (jumlahSampel - i) / 900.0);
            double gelombang = Math.sin(fase) + 0.55 * Math.sin(2.0 * fase) + 0.30 * Math.sin(3.0 * fase);
            short nilai = (short) Math.max(-32767, Math.min(32767, gelombang * 13000 * 0.28 * amplop));
            buffer[i * 2] = (byte) (nilai & 0xFF);
            buffer[i * 2 + 1] = (byte) ((nilai >> 8) & 0xFF);
        }
        line.write(buffer, 0, buffer.length);
    }

    // Mengisi jeda sunyi antar bunyi dalam milidetik
    private static void tulisJeda(SourceDataLine line, int durasiMs) {
        int jumlahSampel = (int) (44100 * (durasiMs / 1000.0));
        line.write(new byte[jumlahSampel * 2], 0, jumlahSampel * 2);
    }
}
