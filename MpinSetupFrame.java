import javax.swing.*;
import java.awt.*;

public class MpinSetupFrame extends JFrame {
    private final User user;
    private final JFrame backTo; // login frame to return to on cancel

    public MpinSetupFrame(User user, JFrame backTo) {
        this.user = user;
        this.backTo = backTo;

        setTitle("Create MPIN");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(360, 200);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("Create your MPIN", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        root.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel mpinLbl = new JLabel("MPIN (4–6 digits)");
        JPasswordField mpinField = new JPasswordField(8);
        mpinField.setMaximumSize(mpinField.getPreferredSize());

        JLabel confirmLbl = new JLabel("Confirm MPIN");
        JPasswordField confirmField = new JPasswordField(8);
        confirmField.setMaximumSize(confirmField.getPreferredSize());

        JButton save = new JButton("Save MPIN");
        JButton cancel = new JButton("Cancel");

        g.gridx = 0; g.gridy = 0; center.add(mpinLbl, g);
        g.gridx = 1; center.add(mpinField, g);

        g.gridx = 0; g.gridy = 1; center.add(confirmLbl, g);
        g.gridx = 1; center.add(confirmField, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 2; g.anchor = GridBagConstraints.CENTER;
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btns.add(save);
        btns.add(cancel);
        center.add(btns, g);

        save.addActionListener(e -> {
            String m1 = new String(mpinField.getPassword());
            String m2 = new String(confirmField.getPassword());

            if (!m1.matches("\\d{4,6}")) {
                JOptionPane.showMessageDialog(this, "MPIN must be 4–6 digits.");
                return;
            }
            if (!m1.equals(m2)) {
                JOptionPane.showMessageDialog(this, "MPINs do not match.");
                return;
            }
            user.setMpin(m1);
            DataStore.saveUser(user);
            JOptionPane.showMessageDialog(this, "MPIN set successfully.");
            new BankFrame(user, backTo).setVisible(true);
            dispose();
        });

        cancel.addActionListener(e -> {
            backTo.setVisible(true);
            dispose();
        });

        root.add(center, BorderLayout.CENTER);
        setContentPane(root);
    }
}
