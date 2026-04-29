// File: ATMSystem.java

import java.util.*;
import java.io.*;

// -------------------- CUSTOM EXCEPTIONS --------------------
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class InvalidPINException extends Exception {
    public InvalidPINException(String msg) {
        super(msg);
    }
}

// -------------------- ACCOUNT BASE CLASS --------------------
class Account implements Serializable {
    private int accountNumber;
    private String holderName;
    private int pin;
    protected double balance;
    private LinkedList<String> transactions = new LinkedList<>();

    public Account(int accNo, String name, int pin, double balance) {
        this.accountNumber = accNo;
        this.holderName = name;
        this.pin = pin;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePin(int inputPin) throws InvalidPINException {
        if (this.pin != inputPin) {
            throw new InvalidPINException("Invalid PIN!");
        }
        return true;
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited: " + amount);
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance -= amount;
        addTransaction("Withdrawn: " + amount);
    }

    public double getBalance() {
        return balance;
    }

    protected void addTransaction(String msg) {
        if (transactions.size() == 5) transactions.removeFirst();
        transactions.add(msg);
    }

    public void showMiniStatement() {
        System.out.println("Last Transactions:");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

// -------------------- SAVINGS ACCOUNT --------------------
class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(int accNo, String name, int pin, double balance) {
        super(accNo, name, pin, balance);
    }

    public void addInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
    }
}

// -------------------- CURRENT ACCOUNT --------------------

class CurrentAccount extends Account {
    public CurrentAccount(int accNo, String name, int pin, double balance) {
        super(accNo, name, pin, balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance + 1000) { // overdraft
            throw new InsufficientBalanceException("Overdraft limit exceeded!");
        }
        balance -= amount;
    }
}

// -------------------- BANK CLASS --------------------
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();
    private final String FILE_NAME = "accounts.dat";

    public void addAccount(Account acc) {
        accounts.add(acc);
        saveToFile();
    }

    public Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (ArrayList<Account>) ois.readObject();
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }
}

// -------------------- ATM CLASS --------------------
class ATM {
    private Bank bank;
    private Scanner sc = new Scanner(System.in);

    public ATM(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        int choice;
        do {
            System.out.println("\n1. Create Account\n2. Login\n3. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> login();
                case 3 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 3);
    }

    private void createAccount() {
        System.out.print("Enter Acc No: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        System.out.print("Initial Balance: ");
        double bal = sc.nextDouble();

        Account acc = new SavingsAccount(accNo, name, pin, bal);
        bank.addAccount(acc);

        System.out.println("Account Created!");
    }

    private void login() {
        System.out.print("Enter Acc No: ");
        int accNo = sc.nextInt();

        Account acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        try {
            acc.validatePin(pin);
            userMenu(acc);
        } catch (InvalidPINException e) {
            System.out.println(e.getMessage());
        }
    }

    private void userMenu(Account acc) {
        int choice;
        do {
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.MiniStmt 5.Exit");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Amount: ");
                        acc.deposit(sc.nextDouble());
                    }
                    case 2 -> {
                        System.out.print("Amount: ");
                        acc.withdraw(sc.nextDouble());
                    }
                    case 3 -> System.out.println("Balance: " + acc.getBalance());
                    case 4 -> acc.showMiniStatement();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (choice != 5);
    }
}

// -------------------- MAIN CLASS --------------------
public class ATMSystem {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.loadFromFile();

        new ATMUI(bank);
    }
}