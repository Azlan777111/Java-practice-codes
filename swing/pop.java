import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class window implements ActionListener {
    JFrame frame = new JFrame("main");
    JButton b1 = new JButton("click me");

    window(){
        b1.setBounds(100,160,200,40);
        b1.addActionListener(this);
        frame.add(b1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        JOptionPane.showMessageDialog(b1, "is clicked");
    }
}
public class pop {
    public static void main(String[] args) {
        window w1 = new window();
    }
}
