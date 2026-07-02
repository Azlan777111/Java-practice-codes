import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class window extends JFrame implements ActionListener{
    JFrame frame = new JFrame("text");
    JTextField tf1 = new JTextField("enter name");
    JButton b1 = new JButton("Submit");
    
    window(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        tf1.setPreferredSize(new Dimension(250, 40));

        b1.addActionListener(this);

        this.add(b1);
        this.add(tf1);

        this.setSize(420,420);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            System.out.println("welcome " + tf1.getText());
        }
    }
}
public class textgui {
    public static void main(String[] args) {
        window w = new window();
    }
}
