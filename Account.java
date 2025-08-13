import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountHolder;
    private double balance;
    private final List<Transaction> transactionHistory;

    private static final DecimalFormat MONEY = new DecimalFormat("#,##0.00");

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add(new Transaction(accountHolder, "Initial Deposit", initialBalance));
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        balance += amount;
        transactionHistory.add(new Transaction(accountHolder, "Deposit", amount));
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > balance) return false;
        balance -= amount;
        transactionHistory.add(new Transaction(accountHolder, "Withdrawal", amount));
        return true;
    }

    public String formatBalance() {
        return "₹" + MONEY.format(balance);
    }
}
