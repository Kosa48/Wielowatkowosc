import javax.swing.*;
import java.util.List;

public class SwingWorker extends JFrame {

    private JButton startButton;
    private JLabel statusLabel;

    public SwingWorker() {

        setTitle("SwingWorker – brak zawieszenia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        startButton = new JButton("Start");
        statusLabel = new JLabel("Czekam...");

        add(startButton, "North");
        add(statusLabel, "South");

        startButton.addActionListener(e -> {

            startButton.setEnabled(false);

            new javax.swing.SwingWorker<Void, String>() {

                @Override
                protected Void doInBackground() throws Exception {
                    for (int i = 0; i < 5; i++) {
                        Thread.sleep(1000);
                        publish("Pracuję... " + (i + 1) + "s");
                    }
                    return null;
                }

                @Override
                protected void process(List<String> chunks) {
                    statusLabel.setText(chunks.get(chunks.size() - 1));
                }

                @Override
                protected void done() {
                    statusLabel.setText("Zakończono pomyślnie!");
                    startButton.setEnabled(true);
                }

            }.execute();
        });

        setSize(300, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SwingWorker::new);
    }
}
