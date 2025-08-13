import javax.swing.*;
import java.awt.*;

public class BankFrame extends JFrame {
    private final User user;
    private final JFrame loginFrame; // reference to return on logout

    private JLabel balanceLabel;
    private JTextArea historyArea;

    public BankFrame(User user, JFrame loginFrame) {
        this.user = user;
        this.loginFrame = loginFrame;

        setTitle("Bank — Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top bar
        JPanel top = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Account Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        top.add(title, BorderLayout.WEST);

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            DataStore.saveUser(user);
            loginFrame.setVisible(true);
            dispose();
        });
        top.add(logout, BorderLayout.EAST);
        root.add(top, BorderLayout.NORTH);

        // Summary card
        JPanel summary = new JPanel(new GridLayout(2, 1));
        summary.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel holder = new JLabel("Account Holder: " + user.getAccount().getAccountHolder());
        holder.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        balanceLabel = new JLabel("Balance: " + user.getAccount().formatBalance());
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        summary.add(holder);
        summary.add(balanceLabel);

        // Actions card
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actions.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton refreshBtn = new JButton("Refresh");

        Dimension btnSize = new Dimension(110, 32);
        depositBtn.setPreferredSize(btnSize);
        withdrawBtn.setPreferredSize(btnSize);
        refreshBtn.setPreferredSize(btnSize);

        actions.add(depositBtn);
        actions.add(withdrawBtn);
        actions.add(refreshBtn);

        // History card
        JPanel history = new JPanel(new BorderLayout());
        history.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        JLabel historyLbl = new JLabel("Transaction History");
        historyLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        historyArea = new JTextArea(12, 40);
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(historyArea);
        history.add(historyLbl, BorderLayout.NORTH);
        history.add(scroll, BorderLayout.CENTER);

        // Center layout grid
        JPanel center = new JPanel(new GridLayout(1, 2, 12, 12));
        JPanel leftCol = new JPanel(new GridLayout(2, 1, 12, 12));
        leftCol.add(summary);
        leftCol.add(actions);
        center.add(leftCol);
        center.add(history);

        root.add(center, BorderLayout.CENTER);
        setContentPane(root);

        // Wire actions
        depositBtn.addActionListener(e -> handleDeposit());
        withdrawBtn.addActionListener(e -> handleWithdraw());
        refreshBtn.addActionListener(e -> refreshUI());

        refreshUI();
    }

    private void handleDeposit() {
        String s = JOptionPane.showInputDialog(this, "Enter deposit amount:");
        if (s == null) return;
        try {
            double amount = Double.parseDouble(s.trim());
            user.getAccount().deposit(amount);
            DataStore.saveUser(user);
            refreshUI();
            JOptionPane.showMessageDialog(this, "Deposited ₹" + String.format("%,.2f", amount));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void handleWithdraw() {
        String s = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
        if (s == null) return;
        try {
            double amount = Double.parseDouble(s.trim());
            boolean ok = user.getAccount().withdraw(amount);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Insufficient balance.");
                return;
            }
            DataStore.saveUser(user);
            refreshUI();
            JOptionPane.showMessageDialog(this, "Withdrew ₹" + String.format("%,.2f", amount));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshUI() {
        balanceLabel.setText("Balance: " + user.getAccount().formatBalance());
        historyArea.setText("");
        for (Transaction t : user.getAccount().getTransactionHistory()) {
            historyArea.append(t.toString() + "\n");
        }
    }
}
