import javax.swing.*;
import java.awt.*;

public class TollSplashScreen {
    public static void main(String[] args) {
        JWindow loading = new JWindow();
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);

        ImageIcon rawIcon = new ImageIcon("Splashscreen.png");
        Image scaledImage = rawIcon.getImage().getScaledInstance(800, 650, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaledImage);
        JLabel image = new JLabel(icon);
        content.add(image, BorderLayout.CENTER); 

        JLabel text = new JLabel("Loading Toll Plaza.....", JLabel.CENTER);
        text.setForeground(Color.WHITE); 
        text.setFont(new Font("Arial", Font.BOLD, 18));
        content.add(text, BorderLayout.SOUTH);

        loading.getContentPane().add(content);
        loading.setSize(800, 700);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        loading.setLocation((screen.width - 800) / 2, (screen.height - 700) / 2);
        loading.setVisible(true);
        loading.paint(loading.getGraphics());

        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        loading.dispose();
    }
}