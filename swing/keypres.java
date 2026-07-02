import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class window extends JFrame implements KeyListener {
    JFrame frame = new JFrame("main");

    window(){

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420,420);
        this.addKeyListener(this);
        this.setLayout(null);
        this.setVisible(true);
    }
    public void keyTyped(KeyEvent e){
        
    }
    public void keyPressed(KeyEvent e){

    }
    public void keyReleased(KeyEvent e){
        System.out.println("released: " + e.getKeyChar());
    }
}
public class keypres {
    public static void main(String[] args) {
        window w1 = new window();
    }
}
