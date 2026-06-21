package m4;

import javax.swing.*;
import java.awt.*;

class PolygonDemo extends JPanel {

    public void paint(Graphics g) {

        // x-coordinates
        int x[] = {100, 150, 250, 200, 120};

        // y-coordinates
        int y[] = {100, 50, 100, 200, 200};

        // RGB format for green color
        Color greenColor = new Color(0, 255, 0);

        g.setColor(greenColor);

        // Drawing filled polygon
        g.fillPolygon(x, y, 5);
    }
}

public class q83 {

    public static void main(String args[]) {

        JFrame frame = new JFrame("Polygon Example");

        PolygonDemo panel = new PolygonDemo();

        frame.add(panel);

        frame.setSize(400, 400);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}
