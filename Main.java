import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Use a clean, professional look
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        // Load or create default user on first run
        User user = DataStore.loadUser();
        if (user == null) {
            user = new User("user123", "pass123", "Ramesh N Sharma", 5000.00);
            DataStore.saveUser(user);
        }

        User finalUser = user;
        SwingUtilities.invokeLater(() -> new LoginFrame(finalUser).setVisible(true));
    }
}
