import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GaleriHewan extends JFrame {

    public GaleriHewan() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setIconImage(ImageUtil.buatIkonAplikasi());

        setJMenuBar(buatMenuBar());

        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 0));
        panelGaleri.setBackground(Color.WHITE);
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk Guk! Ayo main lempar bola!"));
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow Meow! Elus kepalaku dong!"));
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt Cittt! Aku lagi makan kuaci!"));

        add(panelGaleri, BorderLayout.CENTER);
        add(buatTombolSapa(), BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        Hewan hewan = new Hewan(namaHewan, namaFile, suara, sapaan);
        return new KartuHewanPanel(hewan, this);
    }

    private JMenuBar buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanSapaSemuaMenu();
            }
        });

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
        itemKeluar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                konfirmasiKeluar();
            }
        });

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCaraInteraksi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanPetunjuk();
            }
        });

        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);

        return menuBar;
    }

    private JButton buatTombolSapa() {
        JButton tombol = new JButton("Sapa Mereka!");
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombol.setToolTipText("Kirim sapaan kepada seluruh hewan sekaligus");
        tombol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanSapaSemuaTombol();
            }
        });
        return tombol;
    }

    public void sapaSatuHewan(Hewan hewan) {
        JOptionPane.showMessageDialog(
                this,
                hewan.getNama() + " berkata: \"" + hewan.getSapaan() + "\"",
                "Sapa " + hewan.getNama(),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void tampilkanSapaSemuaMenu() {
        JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!");
    }

    public void tampilkanSapaSemuaTombol() {
        String pesan = "Halo teman-teman kecil!\n"
                + "Anjing: Guk Guk!\n"
                + "Kucing: Meow Meow!\n"
                + "Hamster: Ciittt Cittt!";
        JOptionPane.showMessageDialog(this, pesan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPetunjuk() {
        String petunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        JOptionPane.showMessageDialog(this, petunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
    }

    public void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
