import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;
import javax.swing.*;

public class ImageUtil {

    public static ImageIcon muatGambarSkala(String namaFile, int ukuran) {
        try {
            File fileGambar = new File(namaFile);
            if (!fileGambar.exists() || !fileGambar.isFile()) {
                return null;
            }
            BufferedImage gambarAsli = ImageIO.read(fileGambar);
            if (gambarAsli == null) {
                return null;
            }
            Image gambarSkala = gambarAsli.getScaledInstance(ukuran, ukuran, Image.SCALE_SMOOTH);
            return new ImageIcon(gambarSkala);
        } catch (IOException ex) {
            return null;
        }
    }

    public static Image buatIkonAplikasi() {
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
}
