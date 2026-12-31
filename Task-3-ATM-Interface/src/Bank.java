import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();

        accounts.add(new Account("USER001", "1234", "Raj", 10000));
        accounts.add(new Account("USER002", "5678", "Arun", 15000));
        accounts.add(new Account("USER003", "9012", "Kumar", 20000));
    }

    public Account authenticate(String userId, String pin) {

        for (Account account : accounts) {
            if (account.getUserId().equals(userId)
                    && account.validatePin(pin)) {
                return account;
            }
        }

        return null;
    }

    public Account findAccount(String userId) {

        for (Account account : accounts) {
            if (account.getUserId().equals(userId)) {
                return account;
            }
        }

        return null;
    }
}