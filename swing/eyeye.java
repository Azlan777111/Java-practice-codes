import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class window extends JFrame implements ActionListener {
    JPasswordField pass = new JPasswordField(15);
    JTextField id = new JTextField(20);
    JTextArea ja = new JTextArea();
    JButton reset = new JButton("reset");
    JButton ok = new JButton("ok");

    window(){
        ja.setVisible(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());

        this.add(new JLabel("password: "));
        this.add(pass);
        this.add(new JLabel("login id : "));
        this.add(id);
        this.add(ok);
        this.add(reset);
        this.add(ja);

        pass.addActionListener(this);
        id.addActionListener(this);
        ok.addActionListener(this);
        reset.addActionListener(this);

        this.setSize(1200,400);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ok){
            String iden = ok.getText();
            String p = new String(pass== .getPassword());
            ja.setText( p + " " + iden);
            ja.setVisible(true);
        }
        
    }
}
public class eyeye{
    public static void main(String[] args) {
        new window();
    }
}
