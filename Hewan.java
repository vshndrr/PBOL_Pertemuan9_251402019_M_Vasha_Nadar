public class Hewan {

    private final String nama;
    private final String namaFile;
    private final String suara;
    private final String sapaan;

    public Hewan(String nama, String namaFile, String suara, String sapaan) {
        this.nama = nama;
        this.namaFile = namaFile;
        this.suara = suara;
        this.sapaan = sapaan;
    }

    public String getNama() {
        return nama;
    }

    public String getNamaFile() {
        return namaFile;
    }

    public String getSuara() {
        return suara;
    }

    public String getSapaan() {
        return sapaan;
    }
}
