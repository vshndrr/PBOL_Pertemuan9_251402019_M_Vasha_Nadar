// Mengimpor paket AWT untuk BorderLayout, GridLayout, warna, ukuran, dan kursor
import java.awt.*;
// Mengimpor paket event untuk ActionListener, KeyEvent, dan WindowAdapter
import java.awt.event.*;
// Mengimpor paket Swing untuk JFrame, JMenuBar, JButton, dan JOptionPane
import javax.swing.*;

// Kelas utama jendela aplikasi yang mewarisi JFrame
public class GaleriHewan extends JFrame {

    // Konstruktor untuk mengatur properti jendela, menu bar, galeri kartu, dan tombol bawah
    public GaleriHewan() {
        // Mengatur judul, ukuran 750x480, posisi tengah layar, serta ukuran minimum agar kartu tidak terpotong
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setMinimumSize(new Dimension(680, 440));
        setLocationRelativeTo(null);
        // Menonaktifkan tutup otomatis agar tombol X dialihkan ke dialog konfirmasi keluar
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        // Memasang ikon jendela kustom sebagai improvisasi tampilan frame
        setIconImage(ImageUtil.buatIkonAplikasi());

        // Memasang menu bar yang berisi menu File dan Bantuan
        setJMenuBar(buatMenuBar());

        // Menyiapkan panel tengah berlatar putih dengan GridLayout 1 baris 3 kolom dan padding di setiap sisi
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 0));
        panelGaleri.setBackground(Color.WHITE);
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Membuat ketiga kartu hewan secara berurutan menggunakan satu method yang sama
        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk Guk! Ayo main lempar bola!"));
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow Meow! Elus kepalaku dong!"));
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt Cittt! Aku lagi makan kuaci!"));

        // Memasang panel galeri di tengah dan tombol sapa di bagian bawah frame
        add(panelGaleri, BorderLayout.CENTER);
        JButton tombolSapa = buatTombolSapa();
        add(tombolSapa, BorderLayout.SOUTH);

        // Menjadikan tombol "Sapa Mereka!" sebagai default button agar bisa dipicu dengan tombol Enter
        getRootPane().setDefaultButton(tombolSapa);
        // Mendaftarkan tombol Escape agar memicu konfirmasi keluar dari mana saja di dalam jendela
        daftarkanShortcutEscape();

        // Menambahkan WindowAdapter agar klik tombol X memanggil konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    // Method tunggal yang dipanggil berulang untuk membuat objek Hewan dan panel kartunya
    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        Hewan hewan = new Hewan(namaHewan, namaFile, suara, sapaan);
        return new KartuHewanPanel(hewan, this);
    }

    // Membangun JMenuBar beserta menu File, Bantuan, dan shortcut keyboard-nya
    private JMenuBar buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File dengan mnemonic Alt+F
        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);

        // Membuat item "Sapa Semua Hewan" dengan shortcut Ctrl+S
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanSapaSemuaMenu();
            }
        });

        // Membuat item "Keluar" dengan shortcut Ctrl+Q yang memanggil konfirmasi keluar
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
        itemKeluar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                konfirmasiKeluar();
            }
        });

        // Menyusun item menu File dengan garis pemisah sebelum Keluar
        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        // Membuat menu Bantuan dengan mnemonic Alt+B
        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Membuat item "Cara Interaksi" dengan shortcut F1
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCaraInteraksi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanPetunjuk();
            }
        });

        menuBantuan.add(itemCaraInteraksi);

        // Memasukkan kedua menu ke dalam menu bar utama
        menuBar.add(menuFile);
        menuBar.add(menuBantuan);

        return menuBar;
    }

    // Membuat tombol "Sapa Mereka!" di bagian bawah jendela dengan huruf tebal dan kursor tangan
    private JButton buatTombolSapa() {
        JButton tombol = new JButton("Sapa Mereka!");
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setPreferredSize(new Dimension(0, 34));
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombol.setToolTipText("Kirim sapaan kepada seluruh hewan sekaligus (atau tekan Enter)");
        tombol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanSapaSemuaTombol();
            }
        });
        return tombol;
    }

    // Mendaftarkan aksi tombol Escape pada root pane sebagai jalan pintas konfirmasi keluar
    private void daftarkanShortcutEscape() {
        KeyStroke escapeStroke = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0);
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(escapeStroke, "KONFIRMASI_KELUAR");
        getRootPane().getActionMap().put("KONFIRMASI_KELUAR", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    // Menampilkan dialog sapaan khusus ketika gambar salah satu hewan diklik
    public void sapaSatuHewan(Hewan hewan) {
        JOptionPane.showMessageDialog(
                this,
                hewan.getNama() + " berkata: \"" + hewan.getSapaan() + "\"",
                "Sapa " + hewan.getNama(),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Menampilkan dialog saat item menu "Sapa Semua Hewan" dipilih
    public void tampilkanSapaSemuaMenu() {
        JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!");
    }

    // Menampilkan dialog empat baris sapaan saat tombol "Sapa Mereka!" ditekan
    public void tampilkanSapaSemuaTombol() {
        String pesan = "Halo teman-teman kecil!\n"
                + "Anjing: Guk Guk!\n"
                + "Kucing: Meow Meow!\n"
                + "Hamster: Ciittt Cittt!";
        JOptionPane.showMessageDialog(this, pesan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
    }

    // Menampilkan dialog petunjuk penggunaan aplikasi berisi tiga poin utama
    public void tampilkanPetunjuk() {
        String petunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        JOptionPane.showMessageDialog(this, petunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method tunggal konfirmasi keluar yang dipakai oleh tombol X, menu Keluar, dan tombol Escape
    public void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        // Menghentikan aplikasi hanya jika pengguna memilih Ya
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // Method main sebagai titik masuk utama program pada kelas yang mewarisi JFrame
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
