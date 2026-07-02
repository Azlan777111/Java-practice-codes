import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class window extends JFrame implements ActionListener{
    JFrame frame = new JFrame("main");
    JTextField id;
    JTextArea output;
    JPasswordField pass;
    JPanel p1;
    JPanel p2;
    JButton ok;
    JButton reset;

    window(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200,400);
        this.setLayout(new FlowLayout());
        
        p1 = new JPanel();
        p2 = new JPanel();
        pass = new JPasswordField(15);
        id = new JTextField(20);
        ok = new JButton("Ok");
        reset = new JButton("reset");
        output = new JTextArea();
        output.setVisible(false);
        
        p1.add(new JLabel("Login ID: "));
        p1.add(id);
        p1.add(new JLabel("Password: "));
        p1.add(pass);
        
        this.add(p1);
        
        p2.add(ok);
        p2.add(reset);
        p2.add(output);
        
        this.add(p1);
        this.add(p2);
        
        pass.addActionListener(this);
        id.addActionListener(this);
        ok.addActionListener(this);
        reset.addActionListener(this);

        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ok){
            String login = id.getText();
            String passw = new String(pass.getPassword());
            output.setText("ID: " + login + "\nPassword: " + passw);
            output.setVisible(true);
        }
        if(e.getSource() == reset){
            id.setText("");
            pass.setText("");
            output.setText("");

            output.setVisible(false);
        }
    }
}
public class wideeye {
    public static void main(String[] args) {
        window w1 = new window();
    }
}
