import java.awt.*;
import java.net.URL;
import javax.swing.*;

public class imageNormal {
    private static int width = 500;
    private static int height = 500;

    // CODE HERE NOT NECESSARY (YET) UNLESS DOING JUMPSCARE LATER (ERRORS RIGHT NOW)
    // public static void showImageN(String title, String path){
    //     JFrame frame = new JFrame(title);
    //     frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    //     frame.setSize(500, 500);
    //     frame.setLocationRelativeTo(null);
    //     JPanel panel = new JPanel();

    //     JLabel imageLabel = new JLabel();
    //     Dimension size = new Dimension(width, height);
    //     imageLabel.setIcon(loadImage(path));
    //     panel.add(imageLabel);
    //     frame.add(panel);
    //     frame.setVisible(true);
    // }

    // public static ImageIcon loadImage(String path){
    //     return loadImage(path, width, height);
    // }

    public static ImageIcon loadImage(String path, int maxWidth, int maxHeight){
        URL imageUrl = imageNormal.class.getResource(path);

        if(imageUrl == null){
            return null;
        }

        ImageIcon raw = new ImageIcon(imageUrl);
        int originalW = raw.getIconWidth();
        int originalH = raw.getIconHeight();
        // case check
        if(originalW <= 0 || originalH <= 0){
            return null;
        }

        double adjust = Math.min((double) maxWidth / originalW, (double) maxHeight / originalH);
        int newW = (int) (originalW*adjust);
        int newH = (int) (originalH*adjust);
        Image correctedImage = raw.getImage().getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
        return new ImageIcon(correctedImage);
    }
}
