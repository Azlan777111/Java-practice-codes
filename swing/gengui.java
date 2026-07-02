import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class mygui extends JFrame implements ActionListener{
    JFrame jf = new JFrame();
    JRadioButton male = new JRadioButton("male");
    JRadioButton female = new JRadioButton("female");
    JButton submit = new JButton("submit");

    mygui(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        jf.add(male);
        jf.add(female);
        jf.add(submit);

        male.addActionListener(this);
        female.addActionListener(this);
        submit.addActionListener(this);

        this.setSize(420,420);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(male.isSelected()){
            JOptionPane.showMessageDialog(this, "male is selected");
        } else if (female.isSelected()){
            JOptionPane.showMessageDialog(this, "female is selected");
        } else {
            JOptionPane.showMessageDialog(this, "no msg selected");
        }
    }

}
public class gengui {
    public static void main(String[] args) {
        mygui mg = new mygui();
    }
}
