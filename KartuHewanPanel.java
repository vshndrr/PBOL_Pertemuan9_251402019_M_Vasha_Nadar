import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class KartuHewanPanel extends JPanel {

    private static final int UKURAN_GAMBAR = 190;

    public KartuHewanPanel(Hewan hewan, GaleriHewan parentFrame) {
        setLayout(new BorderLayout(0, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + hewan.getNama() + " (klik kanan untuk menu)");

        ImageIcon ikonHewan = ImageUtil.muatGambarSkala(hewan.getNamaFile(), UKURAN_GAMBAR);
        if (ikonHewan != null) {
            labelGambar.setIcon(ikonHewan);
        } else {
            labelGambar.setOpaque(true);
            labelGambar.setBackground(Color.LIGHT_GRAY);
            labelGambar.setText("<html><center>[" + hewan.getNamaFile() + "<br>tidak ditemukan]</center></html>");
        }

        JLabel labelSuara = new JLabel(hewan.getSuara(), SwingConstants.CENTER);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelSuara.setForeground(Color.BLACK);

        labelGambar.setComponentPopupMenu(buatPopupMenu(hewan, parentFrame));

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(hewan.getSuara() + "!");
                setBackground(new Color(242, 247, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(hewan.getSuara());
                setBackground(Color.WHITE);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    parentFrame.sapaSatuHewan(hewan);
                }
            }
        });

        add(labelGambar, BorderLayout.CENTER);
        add(labelSuara, BorderLayout.SOUTH);
    }

    private JPopupMenu buatPopupMenu(Hewan hewan, GaleriHewan parentFrame) {
        JPopupMenu popup = new JPopupMenu();

        JMenuItem itemSapaHewan = new JMenuItem("Sapa " + hewan.getNama());
        itemSapaHewan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.sapaSatuHewan(hewan);
            }
        });

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.tampilkanSapaSemuaTombol();
            }
        });

        JMenuItem itemPetunjuk = new JMenuItem("Cara Interaksi");
        itemPetunjuk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.tampilkanPetunjuk();
            }
        });

        popup.add(itemSapaHewan);
        popup.add(itemSapaSemua);
        popup.addSeparator();
        popup.add(itemPetunjuk);

        return popup;
    }
}
