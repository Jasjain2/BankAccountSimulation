import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountId;
    private String password;
    private String mpin; // null until set
    private final Account account;

    public User(String accountId, String password, String accountHolder, double initialBalance) {
        this.accountId = accountId;
        this.password = password;
        this.account = new Account(accountHolder, initialBalance);
        this.mpin = null;
    }

    public String getAccountId() {
        return accountId;
    }

    public boolean checkPassword(String input) {
        return password != null && password.equals(input);
    }

    public boolean hasMpin() {
        return mpin != null && !mpin.isEmpty();
    }

    public void setMpin(String mpin) {
        this.mpin = mpin;
    }

    public boolean checkMpin(String input) {
        return mpin != null && mpin.equals(input);
    }

    public Account getAccount() {
        return account;
    }
}
