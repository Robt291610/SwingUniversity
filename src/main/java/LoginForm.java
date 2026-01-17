import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame {
    private JPanel mainPanel;
    private JTextField userText;
    private JPasswordField passwordText;
    private JButton sendButton;


    public LoginForm() {
        initializeForm();
        sendButton.addActionListener(e -> validateForm());
    }

    private void validateForm() {
        var user = this.userText.getText();
        var password = new String(this.passwordText.getPassword());
        if ("admin".equals(user) && "1234".equals(password))
            showMessage("Welcome");
        else if("admin".equals(user))
            showMessage("Password was wrong");
        else if("1234".equals(password))
            showMessage("User was wrong");
        else
            showMessage("Wrong username and password");

    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);

    };

    private void initializeForm() {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setVisible(true);
    }

    public static void main(String[] args) {
        FlatDarculaLaf.setup();
        LoginForm loginForm = new LoginForm();
        loginForm.setVisible(true);
    }

}
