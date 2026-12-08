package newpackage;

import javax.swing.JFrame;
import javax.swing.JMenuBar; 

public class EjemploFrame {
    public static void main(String[] args) {
        JFrame theWindow = new JFrame("Titulo Frame");
        
        JMenuBar cyanMenuBar = new JMenuBar();
        theWindow.setJMenuBar(cyanMenuBar);
        
        theWindow.setSize(220, 100);
        theWindow.setLocationRelativeTo(null);
        theWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        theWindow.setVisible(true);
    }
}