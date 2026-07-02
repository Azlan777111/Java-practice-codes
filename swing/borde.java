import java.awt.*;

import javax.swing.*;
public class borde {
    public static void main(String[] args) {
        JFrame frame = new JFrame("bordering");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel l1 = new JLabel("select ur gender");
        JRadioButton rb1 = new JRadioButton("Male");
        JRadioButton rb2 = new JRadioButton("Female");

        l1.setBounds(150,50,150,30);
        rb1.setBounds(150,100,100,30);
        rb2.setBounds(150,150,100,30);

        panel.add(l1);
        panel.add(rb1);
        panel.add(rb2);

        frame.add(panel);

        frame.setSize(300,300);
        frame.setVisible(true);
    }
}
