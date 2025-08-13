import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountHolder;
    private final String type;
    private final double amount;
    private final String timestamp;

    public Transaction(String accountHolder, String type, double amount) {
        this.accountHolder = accountHolder;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public String toString() {
        return timestamp + " — " + accountHolder + " — " + type + ": ₹" + String.format("%,.2f", amount);
    }
}
