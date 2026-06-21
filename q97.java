package m4;
import javax.swing.*;
import java.awt.event.*;

public class q97 extends JFrame implements ActionListener {

    JButton b;

    JLabel l;

    q97() {

        // Creating button
        b = new JButton("Click");

        // Creating label
        l = new JLabel();

        // Setting bounds
        b.setBounds(100, 50, 100, 30);

        l.setBounds(80, 120, 200, 30);

        // Adding components
        add(b);

        add(l);

        // Registering ActionListener
        b.addActionListener(this);

        // Frame settings
        setSize(300, 250);

        setLayout(null);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Event handling method
    public void actionPerformed(ActionEvent e) {

        l.setText("Button Clicked");
    }

    public static void main(String args[]) {

        new q97();
    }
}