// Mengimpor paket AWT untuk tata letak, warna, kursor, dan ukuran komponen
import java.awt.*;
// Mengimpor paket event untuk menangani aksi klik menu popup dan event mouse
import java.awt.event.*;
// Mengimpor paket Swing untuk komponen JPanel, JLabel, JPopupMenu, Timer, dan BorderFactory
import javax.swing.*;

// Komponen panel khusus yang merepresentasikan satu kartu hewan beserta animasi hover dan interaksinya
public class KartuHewanPanel extends JPanel {

    // Menentukan ukuran tetap gambar hewan sebesar 190x190 piksel sesuai ketentuan
    private static final int UKURAN_GAMBAR = 190;
    // Menyimpan progres animasi warna latar (0.0 = putih, 1.0 = biru lembut)
    private float progresHover = 0f;
    // Menyimpan target animasi apakah kursor sedang berada di atas gambar
    private boolean sedangHover = false;
    // Timer untuk menganimasikan transisi warna latar kartu secara halus
    private final Timer timerAnimasi;

    // Konstruktor untuk menyusun tampilan kartu dan mendaftarkan interaksi mouse pada hewan terkait
    public KartuHewanPanel(Hewan hewan, GaleriHewan parentFrame) {
        // Mengatur tata letak kartu agar gambar di tengah dan label suara di bawahnya
        setLayout(new BorderLayout(0, 10));
        // Menyamakan latar awal kartu dengan panel galeri yang berwarna putih
        setBackground(Color.WHITE);
        // Memberikan jarak dalam kartu agar efek sorotan latar terlihat rapi
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        // Menginisialisasi Timer 16 ms (~60 FPS) untuk transisi warna latar yang mulus saat hover
        timerAnimasi = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (sedangHover && progresHover < 1f) {
                    progresHover = Math.min(1f, progresHover + 0.14f);
                } else if (!sedangHover && progresHover > 0f) {
                    progresHover = Math.max(0f, progresHover - 0.14f);
                } else {
                    ((Timer) e.getSource()).stop();
                }
                // Menghitung interpolasi warna antara putih (255,255,255) dan biru lembut (235,244,255)
                int r = (int) (255 - (20 * progresHover));
                int g = (int) (255 - (11 * progresHover));
                setBackground(new Color(r, g, 255));
            }
        });

        // Menyiapkan label gambar berukuran 190x190 dengan kursor tangan dan tooltip petunjuk
        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        // Memberi border transparan 2 piksel sejak awal supaya ukuran tidak bergeser saat border biru muncul
        labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + hewan.getNama() + " (klik kanan untuk menu)");

        // Memuat gambar hewan yang sudah diskalakan ke 190x190 piksel
        ImageIcon ikonHewan = ImageUtil.muatGambarSkala(hewan.getNamaFile(), UKURAN_GAMBAR);
        if (ikonHewan != null) {
            // Menampilkan gambar jika file berhasil dimuat
            labelGambar.setIcon(ikonHewan);
        } else {
            // Menampilkan kotak abu-abu berisi nama file jika gambar tidak ditemukan agar program tidak error
            labelGambar.setOpaque(true);
            labelGambar.setBackground(Color.LIGHT_GRAY);
            labelGambar.setText("<html><center>[" + hewan.getNamaFile() + "<br>tidak ditemukan]</center></html>");
        }

        // Membuat label suara di bawah gambar dengan huruf tebal sesuai ketentuan
        JLabel labelSuara = new JLabel(hewan.getSuara(), SwingConstants.CENTER);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelSuara.setForeground(Color.BLACK);

        // Memasang popup menu klik kanan sebagai improvisasi interaksi cepat pada tiap kartu
        labelGambar.setComponentPopupMenu(buatPopupMenu(hewan, parentFrame));

        // Menambahkan MouseAdapter untuk menangani efek hover dan klik pada gambar hewan
        labelGambar.addMouseListener(new MouseAdapter() {
            // Memberikan sorotan border biru, teks biru + tanda seru, dan memulai animasi latar saat kursor masuk
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(hewan.getSuara() + "!");
                sedangHover = true;
                timerAnimasi.start();
            }

            // Mengembalikan tampilan border, warna teks, suara, dan animasi latar ke kondisi awal saat kursor keluar
            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(hewan.getSuara());
                sedangHover = false;
                timerAnimasi.start();
            }

            // Menampilkan dialog sapaan unik hanya saat pengguna melakukan klik kiri pada gambar
            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    parentFrame.sapaSatuHewan(hewan);
                }
            }
        });

        // Menambahkan label gambar dan label suara ke dalam panel kartu
        add(labelGambar, BorderLayout.CENTER);
        add(labelSuara, BorderLayout.SOUTH);
    }

    // Membangun menu konteks klik kanan untuk menyapa hewan, mengatur efek suara, atau membuka petunjuk
    private JPopupMenu buatPopupMenu(Hewan hewan, GaleriHewan parentFrame) {
        JPopupMenu popup = new JPopupMenu();

        // Menambahkan opsi untuk menyapa hewan pada kartu yang sedang diklik kanan
        JMenuItem itemSapaHewan = new JMenuItem("Sapa " + hewan.getNama());
        itemSapaHewan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.sapaSatuHewan(hewan);
            }
        });

        // Menambahkan opsi untuk menyapa seluruh hewan sekaligus
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.tampilkanSapaSemuaTombol();
            }
        });

        // Menambahkan opsi toggle efek suara agar pengguna bisa menyalakan atau mematikan audio
        JCheckBoxMenuItem itemSuara = new JCheckBoxMenuItem("Efek Suara", SoundUtil.isAktif());
        itemSuara.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundUtil.toggleAktif();
            }
        });

        // Menambahkan opsi untuk membuka dialog petunjuk penggunaan aplikasi
        JMenuItem itemPetunjuk = new JMenuItem("Cara Interaksi");
        itemPetunjuk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.tampilkanPetunjuk();
            }
        });

        // Menyusun seluruh item ke dalam popup menu dengan pemisah yang rapi
        popup.add(itemSapaHewan);
        popup.add(itemSapaSemua);
        popup.addSeparator();
        popup.add(itemSuara);
        popup.add(itemPetunjuk);

        return popup;
    }
}
