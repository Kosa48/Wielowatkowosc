import javax.swing.*;
import java.awt.*;

public class GlownyView extends JFrame {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;
    JLabel statusLabel;

    public GlownyView() {

        setTitle("Logowanie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        userField = new JTextField();
        passField = new JPasswordField();
        loginButton = new JButton("Zaloguj");
        statusLabel = new JLabel(" ");

        add(new JLabel("Użytkownik:"));
        add(userField);

        add(new JLabel("Hasło:"));
        add(passField);

        add(loginButton);
        add(statusLabel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
