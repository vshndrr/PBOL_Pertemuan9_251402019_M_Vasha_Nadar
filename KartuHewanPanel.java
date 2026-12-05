// Mengimpor paket AWT untuk tata letak, warna, kursor, dan ukuran komponen
import java.awt.*;
// Mengimpor paket event untuk menangani aksi klik menu popup dan event mouse
import java.awt.event.*;
// Mengimpor paket Swing untuk komponen JPanel, JLabel, JPopupMenu, dan BorderFactory
import javax.swing.*;

// Komponen panel khusus yang merepresentasikan satu kartu hewan beserta interaksinya
public class KartuHewanPanel extends JPanel {

    // Menentukan ukuran tetap gambar hewan sebesar 190x190 piksel sesuai ketentuan
    private static final int UKURAN_GAMBAR = 190;

    // Konstruktor untuk menyusun tampilan kartu dan mendaftarkan interaksi mouse pada hewan terkait
    public KartuHewanPanel(Hewan hewan, GaleriHewan parentFrame) {
        // Mengatur tata letak kartu agar gambar di tengah dan label suara di bawahnya
        setLayout(new BorderLayout(0, 10));
        // Menyamakan latar kartu dengan panel galeri yang berwarna putih
        setBackground(Color.WHITE);
        // Memberikan jarak dalam kartu agar efek sorotan latar terlihat rapi
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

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
            // Memberikan sorotan border biru, teks biru + tanda seru, dan latar biru lembut saat kursor masuk
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(hewan.getSuara() + "!");
                setBackground(new Color(242, 247, 255));
            }

            // Mengembalikan tampilan border, warna teks, dan suara ke kondisi awal saat kursor keluar
            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(hewan.getSuara());
                setBackground(Color.WHITE);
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

    // Membangun menu konteks klik kanan untuk menyapa hewan terpilih, menyapa semua, atau membuka petunjuk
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

        // Menambahkan opsi untuk membuka dialog petunjuk penggunaan aplikasi
        JMenuItem itemPetunjuk = new JMenuItem("Cara Interaksi");
        itemPetunjuk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.tampilkanPetunjuk();
            }
        });

        // Menyusun seluruh item ke dalam popup menu dengan pemisah sebelum item bantuan
        popup.add(itemSapaHewan);
        popup.add(itemSapaSemua);
        popup.addSeparator();
        popup.add(itemPetunjuk);

        return popup;
    }
}
