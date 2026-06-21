package m4;

import javax.swing.*;

public class q88 {

    public static void main(String args[]) {

        // Creating frame
        JFrame frame = new JFrame("Swing Form");

        // Creating labels
        JLabel l1 = new JLabel("Name:");
        JLabel l2 = new JLabel("Email:");

        // Creating text fields
        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();

        // Creating button
        JButton b = new JButton("Submit");

        // Setting bounds
        l1.setBounds(50, 50, 100, 30);
        t1.setBounds(150, 50, 150, 30);

        l2.setBounds(50, 100, 100, 30);
        t2.setBounds(150, 100, 150, 30);

        b.setBounds(120, 170, 100, 30);

        // Adding components to frame
        frame.add(l1);
        frame.add(t1);

        frame.add(l2);
        frame.add(t2);

        frame.add(b);

        // Frame settings
        frame.setSize(400, 300);

        frame.setLayout(null);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
