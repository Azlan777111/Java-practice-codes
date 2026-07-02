import javax.swing.*;
public class swing1 {
    public static void main(String[] args) {
        JFrame f = new JFrame();

        JButton b1 = new JButton("click m");
        b1.setBounds(130, 100, 100, 40);

        f.add(b1);

        f.setSize(1000, 200);
        f.setLayout(null);
        f.setVisible(true);
    }
}
