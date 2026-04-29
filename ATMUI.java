// File: ATMUI.java

import javax.swing.*;
import java.awt.*;

public class ATMUI {
    private Bank bank;

    public ATMUI(Bank bank) {
        this.bank = bank;
        showHome();
    }

    // ---------------- HOME ----------------
    private void showHome() {
        JFrame frame = new JFrame("ATM System");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(3, 1));

        JButton createBtn = new JButton("Create Account");
        JButton loginBtn = new JButton("Login");

        frame.add(createBtn);
        frame.add(loginBtn);

        createBtn.addActionListener(e -> {
            frame.dispose();
            showCreateAccount();
        });

        loginBtn.addActionListener(e -> {
            frame.dispose();
            showLogin();
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // ---------------- CREATE ACCOUNT ----------------
    private void showCreateAccount() {
        JFrame frame = new JFrame("Create Account");
        frame.setSize(350, 300);
        frame.setLayout(new GridLayout(5, 2));

        JTextField accField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField pinField = new JTextField();
        JTextField balField = new JTextField();

        JButton createBtn = new JButton("Create");

        frame.add(new JLabel("Account No"));
        frame.add(accField);
        frame.add(new JLabel("Name"));
        frame.add(nameField);
        frame.add(new JLabel("PIN"));
        frame.add(pinField);
        frame.add(new JLabel("Initial Balance"));
        frame.add(balField);
        frame.add(new JLabel(""));
        frame.add(createBtn);

        createBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(accField.getText());
                String name = nameField.getText();
                int pin = Integer.parseInt(pinField.getText());
                double bal = Double.parseDouble(balField.getText());

                Account acc = new SavingsAccount(accNo, name, pin, bal);
                bank.addAccount(acc);

                JOptionPane.showMessageDialog(frame, "Account Created!");
                frame.dispose();
                showHome();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        });

        frame.setVisible(true);
    }

    // ---------------- LOGIN ----------------
    private void showLogin() {
        JFrame frame = new JFrame("Login");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(3, 2));

        JTextField accField = new JTextField();
        JPasswordField pinField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        frame.add(new JLabel("Account No"));
        frame.add(accField);
        frame.add(new JLabel("PIN"));
        frame.add(pinField);
        frame.add(new JLabel(""));
        frame.add(loginBtn);

        loginBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(accField.getText());
                int pin = Integer.parseInt(new String(pinField.getPassword()));

                Account acc = bank.findAccount(accNo);

                if (acc == null) {
                    JOptionPane.showMessageDialog(frame, "Account not found");
                    return;
                }

                acc.validatePin(pin);

                frame.dispose();
                showDashboard(acc);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    // ---------------- DASHBOARD ----------------
    private void showDashboard(Account acc) {
        JFrame frame = new JFrame("Dashboard");
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(6, 1));

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Balance");
        JButton miniBtn = new JButton("Mini Statement");
        JButton logoutBtn = new JButton("Logout");

        frame.add(depositBtn);
        frame.add(withdrawBtn);
        frame.add(balanceBtn);
        frame.add(miniBtn);
        frame.add(logoutBtn);

        depositBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Amount:");
            try {
                acc.deposit(Double.parseDouble(input));
                bank.saveToFile();
                JOptionPane.showMessageDialog(frame, "Deposited!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        withdrawBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Amount:");
            try {
                acc.withdraw(Double.parseDouble(input));
                bank.saveToFile();
                JOptionPane.showMessageDialog(frame, "Withdrawn!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        balanceBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Balance: " + acc.getBalance())
        );

        miniBtn.addActionListener(e -> {
            acc.showMiniStatement();
            JOptionPane.showMessageDialog(frame, "Check console output");
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            showHome();
        });

        frame.setVisible(true);
    }
}