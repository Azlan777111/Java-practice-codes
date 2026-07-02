import javax.swing.*;
import java.awt.*;

class passgui extends JFrame {

    JPasswordField pass;

    passgui() {

        this.setTitle("Password Example");
        this.setSize(400, 300);
        this.setLayout(new FlowLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // password field
        pass = new JPasswordField(15);

        // button
        JButton b1 = new JButton("Login");

        this.add(new JLabel("Enter Password:"));
        this.add(pass);
        this.add(b1);

        this.setVisible(true);
    }

    public static void main(String[] args) {

        new passgui();
    }
}