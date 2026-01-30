import javax.swing.SwingWorker;

public class GlownyController {

    private GlownyView view;
    private UzytkownikModel model;

    public GlownyController(GlownyView view, UzytkownikModel model) {
        this.view = view;
        this.model = model;

        view.loginButton.addActionListener(e -> zaloguj());
    }

    private void zaloguj() {

        String user = view.userField.getText();
        String pass = new String(view.passField.getPassword());

        view.loginButton.setEnabled(false);
        view.statusLabel.setText("Trwa weryfikacja danych...");

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() {
                return model.walidujLogowanie(user, pass);
            }

            @Override
            protected void done() {
                try {
                    boolean ok = get();

                    if (ok) {
                        view.statusLabel.setText("Logowanie pomyślne!");
                    } else {
                        view.statusLabel.setText("Błędny login lub hasło!");
                    }

                } catch (Exception e) {
                    view.statusLabel.setText("Błąd aplikacji");
                }

                view.loginButton.setEnabled(true);
            }

        }.execute();
    }
}
