// Kelas model untuk menyimpan data setiap hewan secara terstruktur
public class Hewan {

    // Menyimpan nama hewan untuk judul dialog dan teks popup menu
    private final String nama;
    // Menyimpan nama file gambar hewan di folder proyek
    private final String namaFile;
    // Menyimpan teks suara khas hewan yang ditampilkan di bawah gambar
    private final String suara;
    // Menyimpan kalimat sapaan unik ketika gambar hewan diklik
    private final String sapaan;

    // Konstruktor untuk menginisialisasi seluruh atribut hewan saat objek dibuat
    public Hewan(String nama, String namaFile, String suara, String sapaan) {
        this.nama = nama;
        this.namaFile = namaFile;
        this.suara = suara;
        this.sapaan = sapaan;
    }

    // Mengembalikan nama hewan
    public String getNama() {
        return nama;
    }

    // Mengembalikan nama file gambar hewan
    public String getNamaFile() {
        return namaFile;
    }

    // Mengembalikan teks suara hewan
    public String getSuara() {
        return suara;
    }

    // Mengembalikan kalimat sapaan khusus hewan
    public String getSapaan() {
        return sapaan;
    }
}
