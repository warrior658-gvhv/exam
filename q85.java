package m4;
import javax.swing.*;
import java.awt.event.*;

public class q85 extends JFrame implements ActionListener {

    JTextField t1, t2, t3;

    JButton b;

    q85() {

        // Creating text fields
        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        // Creating button
        b = new JButton("Add");

        // Setting bounds
        t1.setBounds(50, 50, 100, 30);

        t2.setBounds(50, 100, 100, 30);

        t3.setBounds(50, 150, 100, 30);

        b.setBounds(50, 200, 100, 30);

        // Adding components
        add(t1);
        add(t2);
        add(t3);
        add(b);

        // Registering action listener
        b.addActionListener(this);

        setSize(300, 300);

        setLayout(null);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Action performed on button click
    public void actionPerformed(ActionEvent e) {

        int a = Integer.parseInt(t1.getText());

        int b = Integer.parseInt(t2.getText());

        int sum = a + b;

        t3.setText(String.valueOf(sum));
    }

    public static void main(String args[]) {

        new q85();
    }
}
