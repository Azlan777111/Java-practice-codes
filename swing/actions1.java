import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class actions1 implements ActionListener {
    JFrame frame = new JFrame("click");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JButton b1 = new JButton("click me");
    b1.setBounds(200,200,100,100);
    frame.add(b1);

    ActionListener ls = new ActionListener() {
        
    };
    frame.setSize(400,400);
    frame.setVisible(true);

    
}
