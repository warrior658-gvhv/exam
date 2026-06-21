package m4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q99 extends JFrame implements ActionListener {

    JButton red, green, blue;

    q99() {

        // Creating buttons
        red = new JButton("Red");

        green = new JButton("Green");

        blue = new JButton("Blue");

        // Setting bounds
        red.setBounds(50, 50, 80, 30);

        green.setBounds(150, 50, 80, 30);

        blue.setBounds(250, 50, 80, 30);

        // Adding buttons
        add(red);

        add(green);

        add(blue);

        // Registering ActionListener
        red.addActionListener(this);

        green.addActionListener(this);

        blue.addActionListener(this);

        // Frame settings
        setSize(400, 300);

        setLayout(null);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Handling button click events
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == red) {

            getContentPane().setBackground(Color.RED);
        }

        else if (e.getSource() == green) {

            getContentPane().setBackground(Color.GREEN);
        }

        else if (e.getSource() == blue) {

            getContentPane().setBackground(Color.BLUE);
        }
    }

    public static void main(String args[]) {

        new q99();
    }
}
