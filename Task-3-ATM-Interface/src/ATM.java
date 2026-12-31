import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Account currentAccount;
    private ArrayList<Transaction> transactions;
    private Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
        this.transactions = new ArrayList<>();
    }

    public void start() {

        System.out.println("================================");
        System.out.println("          ATM INTERFACE");
        System.out.println("================================");

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            currentAccount = bank.authenticate(userId, pin);

            if (currentAccount != null) {
                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, " +
                        currentAccount.getAccountHolder());
                showMenu();
                return;
            }

            attempts++;
            System.out.println("Invalid User ID or PIN!");

            if (attempts < 3) {
                System.out.println("Attempts remaining: " +
                        (3 - attempts));
            }
        }

        System.out.println("Account access denied!");
    }

    private void showMenu() {

        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        showTransactionHistory();
                        break;

                    case 2:
                        withdraw();
                        break;

                    case 3:
                        deposit();
                        break;

                    case 4:
                        transfer();
                        break;

                    case 5:
                        System.out.println(
                                "Thank you for using our ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 5);
    }

    private void showTransactionHistory() {

        System.out.println("\n====== TRANSACTION HISTORY ======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }

    private void withdraw() {

        System.out.print("Enter withdrawal amount: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Enter a valid amount.");
                return;
            }

            if (amount > currentAccount.getBalance()) {
                System.out.println("Insufficient Funds!");
                return;
            }

            currentAccount.withdraw(amount);

            transactions.add(new Transaction(
                    "Withdrawal", amount, "Cash withdrawn"));

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: ₹" +
                    currentAccount.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }

    private void deposit() {

        System.out.print("Enter deposit amount: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Enter a valid amount.");
                return;
            }

            currentAccount.deposit(amount);

            transactions.add(new Transaction(
                    "Deposit", amount, "Cash deposited"));

            System.out.println("Deposit successful!");
            System.out.println("Updated Balance: ₹" +
                    currentAccount.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }

    private void transfer() {

        System.out.print("Enter recipient User ID: ");
        String recipientId = scanner.nextLine();

        Account recipient = bank.findAccount(recipientId);

        if (recipient == null ||
                recipientId.equals(currentAccount.getUserId())) {
            System.out.println("Invalid recipient account!");
            return;
        }

        System.out.print("Enter transfer amount: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Enter a valid amount.");
                return;
            }

            if (amount > currentAccount.getBalance()) {
                System.out.println("Insufficient Funds!");
                return;
            }

            currentAccount.withdraw(amount);
            recipient.deposit(amount);

            transactions.add(new Transaction(
                    "Transfer", amount,
                    "Transferred to " + recipientId));

            System.out.println("Transfer successful!");
            System.out.println("Remaining Balance: ₹" +
                    currentAccount.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }
}