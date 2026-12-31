public class Account {

    private String userId;
    private String pin;
    private String accountHolder;
    private double balance;

    public Account(String userId, String pin,
                   String accountHolder, double balance) {

        this.userId = userId;
        this.pin = pin;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}