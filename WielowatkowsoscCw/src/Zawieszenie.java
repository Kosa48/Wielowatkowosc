import javax.swing.*;

public class Zawieszenie extends JFrame {

    private JButton startButton;
    private JLabel statusLabel;

    public Zawieszenie() {

        setTitle("Zawieszenie GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        startButton = new JButton("Start");
        statusLabel = new JLabel("Czekam...");

        add(startButton, "North");
        add(statusLabel, "South");

        startButton.addActionListener(e -> {

            for (int i = 0; i < 5; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                statusLabel.setText("Pracuję... " + (i + 1) + "s");
            }
            statusLabel.setText("Zakończono (zawieszenie)");
        });

        setSize(300, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Zawieszenie::new);
    }
}
