import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {
    private User user;
    private JTextArea transactionArea;
    private JLabel balanceLabel;
    private JLabel accountHolderLabel;

    public BankGUI(User user) {
        this.user = user;

        setTitle("Bank Account Simulation");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        accountHolderLabel = new JLabel("Account Holder: " + user.getAccount().getAccountHolder());
        accountHolderLabel.setFont(new Font("Arial", Font.BOLD, 16));

        balanceLabel = new JLabel("Balance: ₹" + user.getAccount().getBalance());
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(accountHolderLabel);
        topPanel.add(balanceLabel);
        panel.add(topPanel, BorderLayout.NORTH);

        transactionArea = new JTextArea();
        transactionArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(transactionArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        updateTransactionHistory();

        JPanel buttonPanel = new JPanel();
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton refreshButton = new JButton("Refresh");

        depositButton.addActionListener(e -> depositMoney());
        withdrawButton.addActionListener(e -> withdrawMoney());
        refreshButton.addActionListener(e -> updateTransactionHistory());

        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void depositMoney() {
        String input = JOptionPane.showInputDialog(this, "Enter deposit amount:");
        try {
            double amount = Double.parseDouble(input);
            user.getAccount().deposit(amount);
            DataStore.saveUser(user);
            updateTransactionHistory();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
    }

    private void withdrawMoney() {
        String input = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
        try {
            double amount = Double.parseDouble(input);
            if (!user.getAccount().withdraw(amount)) {
                JOptionPane.showMessageDialog(this, "Insufficient balance or invalid amount!");
            }
            DataStore.saveUser(user);
            updateTransactionHistory();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
    }

    private void updateTransactionHistory() {
        balanceLabel.setText("Balance: ₹" + user.getAccount().getBalance());
        transactionArea.setText("");
        for (Transaction t : user.getAccount().getTransactionHistory()) {
            transactionArea.append(t.toString() + "\n");
        }
    }
}
