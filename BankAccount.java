
import java.util.ArrayList;
import java.io.Serializable;

public class BankAccount implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private long accountNumber;
    private double balance;
    private String pin;

    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(String name, long accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;

        if (balance > 0) {
            transactions.add("Initial Deposit: " + balance);
        }
    }

    public String getName() {
        return name;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public boolean verifyPin(String enteredPin) {
        return pin != null && pin.equals(enteredPin);
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 ||
            !Double.isFinite(balance + amount)) {
            System.out.println("Invalid deposit amount!");
            return false;
        }

        balance += amount;
        transactions.add("Deposit: " + amount);

        System.out.println("Deposit successful!");
        System.out.println("Current Balance: " + balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }

        balance -= amount;
        transactions.add("Withdrawal: " + amount);

        System.out.println("Withdrawal successful!");
        System.out.println("Current Balance: " + balance);
        return true;
    }

    public void displayBalance() {
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);
    }

    public void displayTransactions() {
        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }

    public void displayAccountDetails() {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);
    }
}




