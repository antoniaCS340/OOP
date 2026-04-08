package view;

import javax.swing.*;
import java.awt.*;

public class panel extends JLayeredPane {

    Image image;

    public panel(Image img) {
        image=img;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this);
    }
}
