// Mengimpor BorderLayout untuk mengatur tata letak utama jendela menjadi bagian tengah dan bawah
import java.awt.BorderLayout;
// Mengimpor Color untuk memberikan warna latar, teks, dan border saat interaksi
import java.awt.Color;
// Mengimpor Cursor untuk mengubah bentuk kursor menjadi tangan pada komponen yang bisa diklik
import java.awt.Cursor;
// Mengimpor Dimension untuk menetapkan ukuran tetap komponen gambar 190x190 piksel
import java.awt.Dimension;
// Mengimpor Font untuk mengatur ketebalan dan ukuran huruf pada label suara serta tombol
import java.awt.Font;
// Mengimpor Graphics2D untuk menggambar ikon jendela secara terprogram
import java.awt.Graphics2D;
// Mengimpor GridLayout untuk menyusun tiga kartu hewan dalam 1 baris dan 3 kolom
import java.awt.GridLayout;
// Mengimpor Image untuk mengubah ukuran gambar hewan menjadi 190x190 piksel tanpa memotongnya
import java.awt.Image;
// Mengimpor RenderingHints untuk menghaluskan tepi gambar saat membuat ikon aplikasi
import java.awt.RenderingHints;
// Mengimpor ActionEvent untuk menangani kejadian klik pada menu item dan tombol
import java.awt.event.ActionEvent;
// Mengimpor ActionListener untuk mendengarkan aksi dari menu item dan tombol sapa
import java.awt.event.ActionListener;
// Mengimpor KeyEvent untuk menyediakan shortcut keyboard pada menu bar
import java.awt.event.KeyEvent;
// Mengimpor MouseAdapter untuk menangani event hover dan klik mouse tanpa mengimplementasikan semua method
import java.awt.event.MouseAdapter;
// Mengimpor MouseEvent untuk mendapatkan informasi interaksi mouse pada gambar hewan
import java.awt.event.MouseEvent;
// Mengimpor WindowAdapter untuk menangani event penutupan jendela tanpa mengimplementasikan semua method WindowListener
import java.awt.event.WindowAdapter;
// Mengimpor WindowEvent untuk menangkap aksi saat tombol X jendela ditekan
import java.awt.event.WindowEvent;
// Mengimpor BufferedImage untuk membaca gambar dari file dan membuat ikon aplikasi di memori
import java.awt.image.BufferedImage;
// Mengimpor File untuk merepresentasikan lokasi file gambar hewan di folder proyek
import java.io.File;
// Mengimpor IOException untuk menangani kemungkinan kesalahan saat membaca file gambar
import java.io.IOException;
// Mengimpor ImageIO untuk memuat file gambar secara aman ke dalam objek BufferedImage
import javax.imageio.ImageIO;
// Mengimpor BorderFactory untuk membuat garis tepi biru saat hover dan padding pada panel
import javax.swing.BorderFactory;
// Mengimpor ImageIcon untuk menampilkan gambar yang sudah diubah ukurannya di dalam JLabel
import javax.swing.ImageIcon;
// Mengimpor JButton untuk membuat tombol "Sapa Mereka!" di bagian bawah jendela
import javax.swing.JButton;
// Mengimpor JFrame sebagai kelas induk jendela utama aplikasi Galeri Hewan
import javax.swing.JFrame;
// Mengimpor JLabel untuk menampilkan gambar hewan dan label suaranya
import javax.swing.JLabel;
// Mengimpor JMenu untuk membuat menu File dan Bantuan pada menu bar
import javax.swing.JMenu;
// Mengimpor JMenuBar sebagai wadah utama menu bar di bagian atas jendela
import javax.swing.JMenuBar;
// Mengimpor JMenuItem untuk membuat pilihan aksi di dalam menu File dan Bantuan
import javax.swing.JMenuItem;
// Mengimpor JOptionPane untuk menampilkan dialog sapaan, petunjuk, dan konfirmasi keluar
import javax.swing.JOptionPane;
// Mengimpor JPanel untuk mengelompokkan kartu hewan dan panel galeri
import javax.swing.JPanel;
// Mengimpor JPopupMenu sebagai improvisasi menu konteks klik kanan pada kartu hewan
import javax.swing.JPopupMenu;
// Mengimpor KeyStroke untuk mendaftarkan kombinasi tombol shortcut pada menu item
import javax.swing.KeyStroke;
// Mengimpor SwingConstants untuk memusatkan teks label suara dan placeholder gambar
import javax.swing.SwingConstants;
// Mengimpor SwingUtilities untuk memastikan GUI berjalan di Event Dispatch Thread dan mengecek klik kiri mouse
import javax.swing.SwingUtilities;
// Mengimpor UIManager untuk menerapkan Look and Feel bawaan sistem operasi
import javax.swing.UIManager;

// Mendefinisikan kelas utama GaleriHewan yang mewarisi JFrame agar berperan sebagai jendela aplikasi
public class GaleriHewan extends JFrame {

    // Menentukan ukuran standar sisi gambar hewan agar seragam 190x190 piksel
    private static final int UKURAN_GAMBAR = 190;

    // Konstruktor untuk menginisialisasi seluruh pengaturan jendela, menu, kartu hewan, dan tombol
    public GaleriHewan() {
        // Mengatur judul jendela sesuai ketentuan soal
        setTitle("Galeri Hewan");
        // Mengatur ukuran jendela menjadi 750x480 piksel agar ketiga kartu tampil proporsional
        setSize(750, 480);
        // Menempatkan jendela tepat di tengah layar saat pertama kali dijalankan
        setLocationRelativeTo(null);
        // Menonaktifkan penutupan langsung agar tombol X bisa memicu dialog konfirmasi keluar
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Memasang tata letak BorderLayout dengan jarak 10 piksel antarkomponen
        setLayout(new BorderLayout(10, 10));
        // Menetapkan ikon jendela hasil gambar terprogram sebagai improvisasi tampilan
        setIconImage(buatIkonAplikasi());

        // Memasang menu bar yang berisi menu File dan Bantuan ke bagian atas jendela
        setJMenuBar(buatMenuBar());

        // Membuat panel galeri dengan GridLayout 1 baris 3 kolom dan jarak horizontal 20 piksel
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 0));
        // Mengatur latar belakang panel galeri menjadi putih agar terlihat bersih
        panelGaleri.setBackground(Color.WHITE);
        // Memberikan jarak (padding) di setiap sisi panel galeri agar kartu tidak menempel ke tepi jendela
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Menambahkan kartu Anjing di posisi kiri menggunakan method pembuat kartu yang sama
        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk Guk! Ayo main lempar bola!"));
        // Menambahkan kartu Kucing di posisi tengah menggunakan method pembuat kartu yang sama
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow Meow! Elus kepalaku dong!"));
        // Menambahkan kartu Hamster di posisi kanan menggunakan method pembuat kartu yang sama
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt Cittt! Aku lagi makan kuaci!"));

        // Menempatkan panel galeri di bagian tengah frame
        add(panelGaleri, BorderLayout.CENTER);

        // Membuat tombol sapaan massal di bagian bawah jendela
        JButton tombolSapa = buatTombolSapa();
        // Menempatkan tombol di bagian selatan BorderLayout agar membentang selebar jendela
        add(tombolSapa, BorderLayout.SOUTH);

        // Menambahkan WindowAdapter untuk menangkap klik tombol X dan mengalihkannya ke konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            // Meng-override windowClosing agar penutupan jendela tidak langsung mematikan program
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil method konfirmasi keluar yang sama dengan menu item Keluar
                konfirmasiKeluar();
            }
        });
    }

    // Method untuk membangun JMenuBar lengkap dengan menu File, Bantuan, dan shortcut keyboard
    private JMenuBar buatMenuBar() {
        // Membuat objek JMenuBar sebagai wadah menu utama
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File untuk menampung aksi umum aplikasi
        JMenu menuFile = new JMenu("File");
        // Memberikan mnemonic Alt+F sebagai improvisasi aksesibilitas keyboard
        menuFile.setMnemonic(KeyEvent.VK_F);

        // Membuat menu item untuk menyapa seluruh hewan dari menu bar
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Menambahkan shortcut Ctrl+S agar pengguna bisa memicu sapaan dengan cepat
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        // Mendaftarkan ActionListener untuk menampilkan dialog sapaan saat item diklik
        itemSapaSemua.addActionListener(new ActionListener() {
            // Menjalankan aksi ketika menu item "Sapa Semua Hewan" dipilih
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil dialog pesan bahwa semua hewan senang disapa
                tampilkanSapaSemuaMenu();
            }
        });

        // Membuat menu item Keluar untuk menutup aplikasi melalui menu bar
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Menambahkan shortcut Ctrl+Q sebagai improvisasi cara cepat keluar aplikasi
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
        // Mendaftarkan ActionListener untuk memanggil konfirmasi keluar
        itemKeluar.addActionListener(new ActionListener() {
            // Menjalankan aksi ketika menu item "Keluar" dipilih
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil method konfirmasi keluar yang sama dengan tombol X
                konfirmasiKeluar();
            }
        });

        // Memasukkan item "Sapa Semua Hewan" ke dalam menu File
        menuFile.add(itemSapaSemua);
        // Menambahkan garis pemisah antara aksi sapa dan aksi keluar sesuai ketentuan
        menuFile.addSeparator();
        // Memasukkan item "Keluar" di bawah garis pemisah pada menu File
        menuFile.add(itemKeluar);

        // Membuat menu Bantuan untuk menampung informasi cara penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Memberikan mnemonic Alt+B sebagai improvisasi aksesibilitas keyboard
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Membuat menu item "Cara Interaksi" di dalam menu Bantuan
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Menambahkan shortcut F1 sesuai standar tombol bantuan pada aplikasi desktop
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Mendaftarkan ActionListener untuk menampilkan dialog petunjuk interaksi
        itemCaraInteraksi.addActionListener(new ActionListener() {
            // Menjalankan aksi ketika menu item "Cara Interaksi" dipilih
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil method penampil dialog petunjuk
                tampilkanPetunjuk();
            }
        });

        // Memasukkan item "Cara Interaksi" ke dalam menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Menambahkan menu File ke dalam menu bar
        menuBar.add(menuFile);
        // Menambahkan menu Bantuan ke dalam menu bar
        menuBar.add(menuBantuan);

        // Mengembalikan menu bar yang sudah lengkap untuk dipasang pada frame
        return menuBar;
    }

    // Method tunggal yang dipanggil berulang untuk membuat satu kartu hewan beserta interaksi mouse-nya
    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        // Membuat panel kartu dengan BorderLayout agar gambar berada di tengah dan suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        // Mengatur warna latar kartu menjadi putih agar menyatu dengan panel galeri
        kartu.setBackground(Color.WHITE);
        // Memberikan padding tipis di dalam kartu agar efek sorotan latar terlihat rapi
        kartu.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        // Membuat label untuk menampung gambar hewan dengan perataan tengah
        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        // Menetapkan ukuran tetap 190x190 piksel agar ukuran kartu konsisten
        labelGambar.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        // Memberikan border transparan selebar 2 piksel sejak awal agar tata letak tidak bergeser saat hover
        labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        // Mengubah kursor menjadi bentuk tangan untuk menandakan gambar dapat diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menambahkan tooltip sebagai improvisasi petunjuk singkat saat kursor diam di atas gambar
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan + " (klik kanan untuk menu)");

        // Memuat gambar dari file dan mengubah ukurannya ke 190x190 piksel tanpa memotong
        ImageIcon ikonHewan = muatGambarSkala(namaFile);
        // Mengecek apakah gambar berhasil dimuat dari file
        if (ikonHewan != null) {
            // Memasang ikon gambar hewan ke dalam label
            labelGambar.setIcon(ikonHewan);
        } else {
            // Mengaktifkan sifat opaque agar warna latar abu-abu pengganti dapat terlihat
            labelGambar.setOpaque(true);
            // Mengatur latar abu-abu sebagai penanda file gambar tidak ditemukan
            labelGambar.setBackground(Color.LIGHT_GRAY);
            // Menampilkan teks pengganti sesuai ketentuan agar program tidak error saat file hilang
            labelGambar.setText("<html><center>[" + namaFile + "<br>tidak ditemukan]</center></html>");
        }

        // Membuat label suara hewan di bagian bawah gambar dengan perataan tengah
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Mengatur huruf label suara menjadi tebal sesuai ketentuan
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        // Mengatur warna awal teks suara menjadi hitam
        labelSuara.setForeground(Color.BLACK);

        // Membuat popup menu klik kanan sebagai improvisasi interaksi tambahan
        JPopupMenu popupMenu = buatPopupKartu(namaHewan, sapaan);
        // Mengaitkan popup menu dengan label gambar agar muncul saat pengguna klik kanan
        labelGambar.setComponentPopupMenu(popupMenu);

        // Menambahkan MouseAdapter pada label gambar untuk menangani hover dan klik
        labelGambar.addMouseListener(new MouseAdapter() {
            // Menangani kondisi saat kursor masuk ke area gambar hewan
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memberikan border biru pada gambar saat tersorot kursor
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                // Mengubah warna teks suara menjadi biru sebagai umpan balik visual
                labelSuara.setForeground(Color.BLUE);
                // Menambahkan tanda seru di akhir teks suara saat hover
                labelSuara.setText(suara + "!");
                // Memberikan warna latar biru sangat muda pada kartu sebagai improvisasi efek hover
                kartu.setBackground(new Color(242, 247, 255));
            }

            // Menangani kondisi saat kursor keluar dari area gambar hewan
            @Override
            public void mouseExited(MouseEvent e) {
                // Mengembalikan border ke transparan selebar 2 piksel seperti semula
                labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
                // Mengembalikan warna teks suara ke hitam seperti semula
                labelSuara.setForeground(Color.BLACK);
                // Menghapus tanda seru agar isi teks suara kembali seperti semula
                labelSuara.setText(suara);
                // Mengembalikan latar belakang kartu ke putih seperti semula
                kartu.setBackground(Color.WHITE);
            }

            // Menangani kondisi saat gambar hewan diklik oleh pengguna
            @Override
            public void mouseClicked(MouseEvent e) {
                // Memastikan dialog sapaan hanya muncul saat klik kiri agar tidak bentrok dengan popup klik kanan
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Memanggil dialog sapaan khusus untuk hewan yang diklik
                    sapaSatuHewan(namaHewan, sapaan);
                }
            }
        });

        // Menempatkan label gambar di bagian tengah kartu
        kartu.add(labelGambar, BorderLayout.CENTER);
        // Menempatkan label suara di bagian bawah kartu
        kartu.add(labelSuara, BorderLayout.SOUTH);

        // Mengembalikan panel kartu yang sudah siap ditambahkan ke galeri
        return kartu;
    }

    // Method untuk membuat popup menu klik kanan pada setiap kartu hewan
    private JPopupMenu buatPopupKartu(String namaHewan, String sapaan) {
        // Membuat objek JPopupMenu sebagai menu konteks klik kanan
        JPopupMenu popup = new JPopupMenu();

        // Membuat item menu untuk menyapa hewan pada kartu yang diklik kanan
        JMenuItem itemSapaHewan = new JMenuItem("Sapa " + namaHewan);
        // Menambahkan aksi untuk memanggil dialog sapaan hewan tersebut
        itemSapaHewan.addActionListener(new ActionListener() {
            // Menjalankan aksi sapa saat item popup diklik
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menampilkan dialog sapaan untuk hewan terpilih
                sapaSatuHewan(namaHewan, sapaan);
            }
        });

        // Membuat item menu untuk menyapa semua hewan dari menu konteks
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Menambahkan aksi untuk menampilkan dialog sapaan massal
        itemSapaSemua.addActionListener(new ActionListener() {
            // Menjalankan aksi saat item "Sapa Semua Hewan" pada popup dipilih
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil dialog sapaan dari tombol utama
                tampilkanSapaSemuaTombol();
            }
        });

        // Membuat item menu untuk membuka dialog petunjuk dari menu konteks
        JMenuItem itemPetunjuk = new JMenuItem("Cara Interaksi");
        // Menambahkan aksi untuk menampilkan dialog petunjuk
        itemPetunjuk.addActionListener(new ActionListener() {
            // Menjalankan aksi saat item "Cara Interaksi" pada popup dipilih
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menampilkan dialog petunjuk aplikasi
                tampilkanPetunjuk();
            }
        });

        // Memasukkan item sapa hewan ke dalam popup menu
        popup.add(itemSapaHewan);
        // Memasukkan item sapa semua hewan ke dalam popup menu
        popup.add(itemSapaSemua);
        // Menambahkan garis pemisah sebelum item bantuan
        popup.addSeparator();
        // Memasukkan item petunjuk ke dalam popup menu
        popup.add(itemPetunjuk);

        // Mengembalikan popup menu yang sudah dikonfigurasi
        return popup;
    }

    // Method untuk membaca file gambar dan mengubah ukurannya menjadi 190x190 piksel tanpa memotong
    private ImageIcon muatGambarSkala(String namaFile) {
        // Membungkus pembacaan file dalam try-catch agar kegagalan baca tidak menghentikan program
        try {
            // Membuat objek File berdasarkan nama file gambar di folder proyek
            File fileGambar = new File(namaFile);
            // Mengecek apakah file ada dan benar-benar berupa file reguler
            if (!fileGambar.exists() || !fileGambar.isFile()) {
                // Mengembalikan null jika file tidak ditemukan agar fallback abu-abu ditampilkan
                return null;
            }
            // Membaca isi gambar ke dalam BufferedImage menggunakan ImageIO
            BufferedImage gambarAsli = ImageIO.read(fileGambar);
            // Mengecek apakah format file valid dan berhasil dibaca sebagai gambar
            if (gambarAsli == null) {
                // Mengembalikan null jika file bukan gambar yang valid
                return null;
            }
            // Mengubah ukuran gambar menjadi 190x190 piksel dengan algoritma halus tanpa memotong gambar
            Image gambarSkala = gambarAsli.getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
            // Membungkus gambar hasil skala ke dalam ImageIcon untuk dipasang di JLabel
            return new ImageIcon(gambarSkala);
        } catch (IOException ex) {
            // Mengembalikan null bila terjadi kesalahan I/O agar tampilan fallback tetap aman
            return null;
        }
    }

    // Method untuk membuat tombol "Sapa Mereka!" di bagian bawah jendela
    private JButton buatTombolSapa() {
        // Membuat JButton dengan teks "Sapa Mereka!" sesuai ketentuan
        JButton tombol = new JButton("Sapa Mereka!");
        // Mengatur huruf tombol menjadi tebal agar menonjol sebagai tombol aksi utama
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        // Mengubah kursor menjadi bentuk tangan saat berada di atas tombol
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menambahkan tooltip sebagai keterangan tambahan saat kursor diarahkan ke tombol
        tombol.setToolTipText("Kirim sapaan kepada seluruh hewan sekaligus");
        // Mendaftarkan ActionListener untuk menampilkan dialog sapaan saat tombol diklik
        tombol.addActionListener(new ActionListener() {
            // Menjalankan aksi ketika tombol "Sapa Mereka!" ditekan
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil dialog sapaan empat baris berjudul "Sapaan Terkirim"
                tampilkanSapaSemuaTombol();
            }
        });
        // Mengembalikan tombol yang sudah siap dipasang di bagian bawah frame
        return tombol;
    }

    // Method untuk menampilkan dialog sapaan individual saat salah satu gambar hewan diklik
    private void sapaSatuHewan(String namaHewan, String sapaan) {
        // Menampilkan dialog informasi dengan judul "Sapa <nama hewan>" dan pesan kutipan sapaan
        JOptionPane.showMessageDialog(
                this,
                namaHewan + " berkata: \"" + sapaan + "\"",
                "Sapa " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Method untuk menampilkan dialog ketika menu item "Sapa Semua Hewan" dipilih
    private void tampilkanSapaSemuaMenu() {
        // Menampilkan dialog pesan standar sesuai Gambar 4 pada ketentuan soal
        JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!");
    }

    // Method untuk menampilkan dialog empat baris ketika tombol "Sapa Mereka!" diklik
    private void tampilkanSapaSemuaTombol() {
        // Menyusun pesan empat baris sapaan sesuai Gambar 2 pada ketentuan soal
        String pesan = "Halo teman-teman kecil!\n"
                + "Anjing: Guk Guk!\n"
                + "Kucing: Meow Meow!\n"
                + "Hamster: Ciittt Cittt!";
        // Menampilkan dialog berjudul "Sapaan Terkirim" dengan ikon informasi
        JOptionPane.showMessageDialog(this, pesan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method untuk menampilkan dialog petunjuk interaksi dari menu Bantuan -> Cara Interaksi
    private void tampilkanPetunjuk() {
        // Menyusun tiga poin cara menggunakan aplikasi sesuai Gambar 6 pada ketentuan soal
        String petunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        // Menampilkan dialog berjudul "Petunjuk" dengan ikon informasi
        JOptionPane.showMessageDialog(this, petunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method tunggal untuk konfirmasi keluar yang dipanggil oleh tombol X jendela dan menu item "Keluar"
    private void konfirmasiKeluar() {
        // Menampilkan dialog konfirmasi Ya/Tidak dengan judul dan pesan sesuai ketentuan
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        // Memeriksa apakah pengguna memilih Ya untuk keluar dari aplikasi
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menghentikan program secara bersih setelah pengguna mengonfirmasi keluar
            System.exit(0);
        }
    }

    // Method untuk menggambar ikon jejak kaki hewan secara terprogram sebagai improvisasi ikon jendela
    private Image buatIkonAplikasi() {
        // Membuat kanvas gambar berukuran 32x32 piksel dengan dukungan transparansi
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        // Mengambil objek Graphics2D untuk menggambar bentuk ikon pada kanvas
        Graphics2D g2 = ikon.createGraphics();
        // Mengaktifkan anti-aliasing agar tepi lingkaran ikon terlihat halus
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Mengatur warna biru lembut untuk latar belakang ikon
        g2.setColor(new Color(45, 115, 220));
        // Menggambar lingkaran dasar ikon
        g2.fillOval(1, 1, 30, 30);
        // Mengatur warna putih untuk gambar telapak kaki hewan di tengah ikon
        g2.setColor(Color.WHITE);
        // Menggambar bantalan utama telapak kaki di bagian bawah tengah
        g2.fillOval(10, 14, 12, 10);
        // Menggambar jari kaki kiri
        g2.fillOval(6, 9, 5, 6);
        // Menggambar jari kaki tengah
        g2.fillOval(13, 6, 6, 6);
        // Menggambar jari kaki kanan
        g2.fillOval(21, 9, 5, 6);
        // Melepaskan sumber daya Graphics2D setelah selesai menggambar
        g2.dispose();
        // Mengembalikan gambar ikon untuk dipasang pada jendela utama
        return ikon;
    }

    // Titik masuk utama program untuk menjalankan aplikasi Galeri Hewan
    public static void main(String[] args) {
        // Membungkus pengaturan Look and Feel dalam try-catch agar aplikasi tetap berjalan bila gagal
        try {
            // Menerapkan Look and Feel bawaan sistem operasi agar tampilan tombol dan dialog sesuai sistem
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Mengubah label tombol Yes bawaan JOptionPane menjadi "Ya" agar sesuai bahasa aplikasi
            UIManager.put("OptionPane.yesButtonText", "Ya");
            // Mengubah label tombol No bawaan JOptionPane menjadi "Tidak" agar sesuai bahasa aplikasi
            UIManager.put("OptionPane.noButtonText", "Tidak");
        } catch (Exception ex) {
            // Mengabaikan error Look and Feel karena Swing akan otomatis memakai tampilan bawaan Java
        }

        // Menjalankan pembuatan dan penampilan jendela di Event Dispatch Thread agar thread-safe
        SwingUtilities.invokeLater(new Runnable() {
            // Mengeksekusi inisialisasi jendela utama di thread antarmuka grafis
            @Override
            public void run() {
                // Membuat instance GaleriHewan dan langsung menampilkannya ke layar
                new GaleriHewan().setVisible(true);
            }
        });
    }
}
