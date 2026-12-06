
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class SmartBank {

    private static final Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "accounts.dat";

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = loadAccounts();

        while (true) {

            System.out.println("\n===== SMART BANK =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.println("6. Transaction History");
            System.out.println("7. Search Account");
            System.out.println("8. Delete Account");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1: {
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    long accNo = readLong("Enter account number: ");

                    if (accNo <= 0) {
                        System.out.println("Invalid account number!");
                        break;
                    }

                    if (findAccount(accounts, accNo) != null) {
                        System.out.println("Account number already exists!");
                        break;
                    }

                    double initialDeposit =
                        readDouble("Enter initial deposit: ");

                    if (initialDeposit < 0) {
                        System.out.println("Invalid initial deposit!");
                        break;
                    }

                    System.out.print("Set a 4-digit PIN: ");
                    String pin = sc.nextLine().trim();

                    if (!pin.matches("\\d{4}")) {
                        System.out.println("PIN must contain exactly 4 digits!");
                        break;
                    }

                    BankAccount account =
                        new BankAccount(name, accNo, initialDeposit);

                    account.setPin(pin);
                    accounts.add(account);

                    saveAccounts(accounts);
                    System.out.println("Account created successfully!");
                    break;
                }

                case 2: {
                    long accNo = readLong("Enter account number: ");
                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    double amount =
                        readDouble("Enter deposit amount: ");

                    if (acc.deposit(amount)) {
                        saveAccounts(accounts);
                    }
                    break;
                }

                case 3: {
                    long accNo = readLong("Enter account number: ");
                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    double amount =
                        readDouble("Enter withdrawal amount: ");

                    if (acc.withdraw(amount)) {
                        saveAccounts(accounts);
                    }
                    break;
                }

                case 4: {
                    long accNo = readLong("Enter account number: ");
                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    acc.displayBalance();
                    break;
                }

                case 5:
                    saveAccounts(accounts);
                    System.out.println("Thank you for using SmartBank!");
                    sc.close();
                    return;

                case 6: {
                    long accNo =
                        readLong("Enter account number: ");

                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    acc.displayTransactions();
                    break;
                }

                case 7: {
                    long accNo =
                        readLong("Enter account number to search: ");

                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    acc.displayAccountDetails();
                    break;
                }

                case 8: {
                    long accNo =
                        readLong("Enter account number to delete: ");

                    BankAccount acc = findAccount(accounts, accNo);

                    if (acc == null) {
                        System.out.println("Account not found!");
                        break;
                    }

                    if (!verifyAccountPin(acc)) {
                        break;
                    }

                    if (acc.getBalance() > 0) {
                        System.out.println(
                            "Cannot delete account! Please withdraw the remaining balance first.");
                        break;
                    }

                    System.out.print(
                        "Are you sure you want to delete this account? (yes/no): ");

                    String confirm = sc.nextLine().trim();

                    if (confirm.equalsIgnoreCase("yes")) {
                        accounts.remove(acc);
                        saveAccounts(accounts);
                        System.out.println("Account deleted successfully!");
                    } else {
                        System.out.println("Account deletion cancelled.");
                    }
                    break;
                }

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Safely read an integer
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number!");
            }
        }
    }

    // Safely read a long integer
    public static long readLong(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Long.parseLong(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid account number!");
            }
        }
    }

    // Safely read a finite decimal number
    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value =
                    Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid finite amount!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }

    // Verify PIN
    public static boolean verifyAccountPin(BankAccount acc) {
        System.out.print("Enter 4-digit PIN: ");
        String pin = sc.nextLine().trim();

        if (!acc.verifyPin(pin)) {
            System.out.println("Incorrect PIN!");
            return false;
        }

        return true;
    }

    // Search account
    public static BankAccount findAccount(
        ArrayList<BankAccount> accounts, long accNo) {

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }

        return null;
    }

    // Save account data
    public static void saveAccounts(
        ArrayList<BankAccount> accounts) {

        try (ObjectOutputStream out =
            new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            out.writeObject(accounts);
            System.out.println("Account data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving account data!");
            e.printStackTrace();
        }
    }

    // Load account data
    @SuppressWarnings("unchecked")
    public static ArrayList<BankAccount> loadAccounts() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous account data found.");
            return new ArrayList<>();
        }

        try (ObjectInputStream in =
            new ObjectInputStream(
                new FileInputStream(FILE_NAME))) {

            ArrayList<BankAccount> accounts =
                (ArrayList<BankAccount>) in.readObject();

            System.out.println("Account data loaded successfully!");
            return accounts;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading account data!");
            return new ArrayList<>();
        }
    }
}










