import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;

// Extends Jframe is one way to show the form
public class Form extends JFrame {
    private JPanel panel1;

    public Form() {
        showForm();
    }

    private void showForm() {
        setContentPane(panel1); // Show the panel
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Finish the process when closing the app
        setSize(600,400);
        setLocationRelativeTo(null); // Center the window
    }

    public static void main(String[] args) {
        FlatDarculaLaf.setup(); // Set look and feel to dark.(import a library on maven)
        Form form = new Form();
        form.setVisible(true);
    }
}
