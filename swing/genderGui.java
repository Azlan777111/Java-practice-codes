import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class window extends JFrame implements ActionListener{
    JRadioButton rb1 = new JRadioButton("MALE");
    JRadioButton rb2 = new JRadioButton("FEMALE");
    JButton b1 = new JButton("submit");

    window(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        rb1.setBounds(210, 100, 100,30);
        rb2.setBounds(210, 140, 100,30);
        b1.setBounds(210,220,100,30);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(rb1);
        bg1.add(rb2);
        
        this.add(rb1);
        this.add(rb2);
        this.add(b1);

        rb1.addActionListener(this);
        rb2.addActionListener(this);
        b1.addActionListener(this);
        
        this.setSize(420,420);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if (rb1.isSelected()) {
            JOptionPane.showMessageDialog(this,"Selected Gender: Male");
        }

        else if (rb2.isSelected()) {
            JOptionPane.showMessageDialog(this, "Selected Gender: Female");
        }

        else {
            JOptionPane.showMessageDialog(this,"No selection");
        }
    }
}
public class genderGui {
    public static void main(String[] args) {
        window w = new window();
    }
}
