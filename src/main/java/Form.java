import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// Extends Jframe is one way to show the form
public class Form extends JFrame {
    private JPanel PrincipalPanel;
    private JTextField textField;
    private JLabel replicatorLabel;

    public Form() {
        showForm();
//        textField.addActionListener(e -> {
//            replicate();
//        });
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                replicate();
            }
        });
    }

    private void replicate() {
        this.replicatorLabel.setText(this.textField.getText());

    }

    private void showForm() {
        setContentPane(PrincipalPanel); // Show the panel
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
