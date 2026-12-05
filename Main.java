import javax.swing.*;

public class Main {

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
