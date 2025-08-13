import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final User user;

    public LoginFrame(User user) {
        this.user = user;
        setTitle("Bank — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 340);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("Welcome to Nimbus Bank", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        root.add(title, BorderLayout.NORTH);

        // Card with compact fields
        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        // Tabs for two login modes
        JTabbedPane tabs = new JTabbedPane();

        // --- Tab 1: ID + Password ---
        JPanel idPassPanel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.WEST;

        JLabel idLbl = new JLabel("Account ID");
        JTextField idField = new JTextField(14);              // compact
        idField.setMaximumSize(idField.getPreferredSize());

        JLabel pwLbl = new JLabel("Password");
        JPasswordField pwField = new JPasswordField(14);      // compact
        pwField.setMaximumSize(pwField.getPreferredSize());

        JCheckBox showPw = new JCheckBox("Show");
        showPw.addActionListener(e -> pwField.setEchoChar(showPw.isSelected() ? (char)0 : (Character)UIManager.get("PasswordField.echoChar")));

        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(120, 30));

        g.gridx = 0; g.gridy = 0; idPassPanel.add(idLbl, g);
        g.gridx = 1; idPassPanel.add(idField, g);

        g.gridx = 0; g.gridy = 1; idPassPanel.add(pwLbl, g);
        g.gridx = 1; idPassPanel.add(pwField, g);
        g.gridx = 2; idPassPanel.add(showPw, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 3; g.anchor = GridBagConstraints.CENTER;
        idPassPanel.add(loginBtn, g);

        loginBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String pw = new String(pwField.getPassword());
            if (id.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Account ID and Password.");
                return;
            }
            if (!user.getAccountId().equals(id) || !user.checkPassword(pw)) {
                JOptionPane.showMessageDialog(this, "Invalid Account ID or Password.");
                return;
            }
            // If no MPIN yet, force setup; else go to dashboard
            if (!user.hasMpin()) {
                new MpinSetupFrame(user, this).setVisible(true);
                setVisible(false);
            } else {
                new BankFrame(user, this).setVisible(true);
                setVisible(false);
            }
        });

        // --- Tab 2: MPIN ---
        JPanel mpinPanel = new JPanel(new GridBagLayout());
        GridBagConstraints g2 = new GridBagConstraints();
        g2.insets = new Insets(6, 6, 6, 6);
        g2.fill = GridBagConstraints.NONE;
        g2.anchor = GridBagConstraints.WEST;

        JLabel mpinLbl = new JLabel("MPIN (4–6 digits)");
        JPasswordField mpinField = new JPasswordField(8);     // compact
        mpinField.setMaximumSize(mpinField.getPreferredSize());

        JButton mpinLoginBtn = new JButton("Login with MPIN");
        mpinLoginBtn.setPreferredSize(new Dimension(160, 30));

        g2.gridx = 0; g2.gridy = 0; mpinPanel.add(mpinLbl, g2);
        g2.gridx = 1; mpinPanel.add(mpinField, g2);

        g2.gridx = 0; g2.gridy = 1; g2.gridwidth = 2; g2.anchor = GridBagConstraints.CENTER;
        mpinPanel.add(mpinLoginBtn, g2);

        mpinLoginBtn.addActionListener(e -> {
            String mpin = new String(mpinField.getPassword());
            if (mpin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your MPIN.");
                return;
            }
            if (!user.hasMpin()) {
                JOptionPane.showMessageDialog(this, "MPIN not set yet. Log in with ID & Password first to create an MPIN.");
                return;
            }
            if (!user.checkMpin(mpin)) {
                JOptionPane.showMessageDialog(this, "Invalid MPIN.");
                return;
            }
            new BankFrame(user, this).setVisible(true);
            setVisible(false);
        });

        tabs.addTab("ID & Password", idPassPanel);
        tabs.addTab("MPIN", mpinPanel);

        card.add(tabs);
        root.add(card, BorderLayout.CENTER);

       
        setContentPane(root);
    }
}
