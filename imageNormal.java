import java.awt.*;
import java.net.URL;
import javax.swing.*;

public class imageNormal {

    public static ImageIcon loadImage(String path, int maxWidth, int maxHeight){
        String resourcePath = "/" + path;
        System.out.println("Classpath root: " + imageNormal.class.getResource("/")); //TEMP
        URL imageUrl = imageNormal.class.getResource(resourcePath);

        //TEMP
        System.out.println("Loading: " + resourcePath + " -> " + imageUrl);
        // TEMP END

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
