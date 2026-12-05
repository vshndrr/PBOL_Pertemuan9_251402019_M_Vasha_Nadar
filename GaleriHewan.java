import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;
import javax.swing.*;

public class GaleriHewan extends JFrame {

    private static final int UKURAN_GAMBAR = 190;

    public GaleriHewan() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setIconImage(buatIkonAplikasi());

        setJMenuBar(buatMenuBar());

        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 0));
        panelGaleri.setBackground(Color.WHITE);
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk Guk! Ayo main lempar bola!"));
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow Meow! Elus kepalaku dong!"));
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt Cittt! Aku lagi makan kuaci!"));

        add(panelGaleri, BorderLayout.CENTER);

        JButton tombolSapa = buatTombolSapa();
        add(tombolSapa, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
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

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan + " (klik kanan untuk menu)");

        ImageIcon ikonHewan = muatGambarSkala(namaFile);
        if (ikonHewan != null) {
            labelGambar.setIcon(ikonHewan);
        } else {
            labelGambar.setOpaque(true);
            labelGambar.setBackground(Color.LIGHT_GRAY);
            labelGambar.setText("<html><center>[" + namaFile + "<br>tidak ditemukan]</center></html>");
        }

        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelSuara.setForeground(Color.BLACK);

        JPopupMenu popupMenu = buatPopupKartu(namaHewan, sapaan);
        labelGambar.setComponentPopupMenu(popupMenu);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(suara + "!");
                kartu.setBackground(new Color(242, 247, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(suara);
                kartu.setBackground(Color.WHITE);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    sapaSatuHewan(namaHewan, sapaan);
                }
            }
        });

        kartu.add(labelGambar, BorderLayout.CENTER);
        kartu.add(labelSuara, BorderLayout.SOUTH);

        return kartu;
    }

    private JPopupMenu buatPopupKartu(String namaHewan, String sapaan) {
        JPopupMenu popup = new JPopupMenu();

        JMenuItem itemSapaHewan = new JMenuItem("Sapa " + namaHewan);
        itemSapaHewan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sapaSatuHewan(namaHewan, sapaan);
            }
        });

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanSapaSemuaTombol();
            }
        });

        JMenuItem itemPetunjuk = new JMenuItem("Cara Interaksi");
        itemPetunjuk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanPetunjuk();
            }
        });

        popup.add(itemSapaHewan);
        popup.add(itemSapaSemua);
        popup.addSeparator();
        popup.add(itemPetunjuk);

        return popup;
    }

    private ImageIcon muatGambarSkala(String namaFile) {
        try {
            File fileGambar = new File(namaFile);
            if (!fileGambar.exists() || !fileGambar.isFile()) {
                return null;
            }
            BufferedImage gambarAsli = ImageIO.read(fileGambar);
            if (gambarAsli == null) {
                return null;
            }
            Image gambarSkala = gambarAsli.getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
            return new ImageIcon(gambarSkala);
        } catch (IOException ex) {
            return null;
        }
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

    private void sapaSatuHewan(String namaHewan, String sapaan) {
        JOptionPane.showMessageDialog(
                this,
                namaHewan + " berkata: \"" + sapaan + "\"",
                "Sapa " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void tampilkanSapaSemuaMenu() {
        JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!");
    }

    private void tampilkanSapaSemuaTombol() {
        String pesan = "Halo teman-teman kecil!\n"
                + "Anjing: Guk Guk!\n"
                + "Kucing: Meow Meow!\n"
                + "Hamster: Ciittt Cittt!";
        JOptionPane.showMessageDialog(this, pesan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
    }

    private void tampilkanPetunjuk() {
        String petunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        JOptionPane.showMessageDialog(this, petunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
    }

    private void konfirmasiKeluar() {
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

    private Image buatIkonAplikasi() {
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = ikon.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(45, 115, 220));
        g2.fillOval(1, 1, 30, 30);
        g2.setColor(Color.WHITE);
        g2.fillOval(10, 14, 12, 10);
        g2.fillOval(6, 9, 5, 6);
        g2.fillOval(13, 6, 6, 6);
        g2.fillOval(21, 9, 5, 6);
        g2.dispose();
        return ikon;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("OptionPane.yesButtonText", "Ya");
            UIManager.put("OptionPane.noButtonText", "Tidak");
        } catch (Exception ex) {
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GaleriHewan().setVisible(true);
            }
        });
    }
}
