import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMSimulation extends JFrame implements ActionListener {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPasswordField pinField;
    private double balance = 1000.0;  // Initial balance
    private final String correctPIN = "1234";

    public ATMSimulation() {
        setTitle("ATM Simulation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // --- Login Panel ---
        JPanel loginPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(new JLabel("Enter PIN:"), gbc);

        pinField = new JPasswordField(10);
        gbc.gridx = 1;
        loginPanel.add(pinField, gbc);

        JButton loginButton = new JButton("Login");
        gbc.gridy = 1; gbc.gridx = 0; gbc.gridwidth = 2;
        loginPanel.add(loginButton, gbc);
        loginButton.addActionListener(this);

        // --- Main Menu Panel ---
        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        JButton checkBalance = new JButton("Check Balance");
        JButton deposit = new JButton("Deposit");
        JButton withdraw = new JButton("Withdraw");
        JButton exit = new JButton("Exit");

        menuPanel.add(checkBalance);
        menuPanel.add(deposit);
        menuPanel.add(withdraw);
        menuPanel.add(exit);

        checkBalance.addActionListener(this);
        deposit.addActionListener(this);
        withdraw.addActionListener(this);
        exit.addActionListener(this);

        mainPanel.add(loginPanel, "login");
        mainPanel.add(menuPanel, "menu");
        add(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Login")) {
            String enteredPIN = new String(pinField.getPassword());
            if (enteredPIN.equals(correctPIN)) {
                cardLayout.show(mainPanel, "menu");
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect PIN!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (command.equals("Check Balance")) {
            JOptionPane.showMessageDialog(this, "Current Balance: ₹" + balance);
        } else if (command.equals("Deposit")) {
            String input = JOptionPane.showInputDialog(this, "Enter deposit amount:");
            if (input != null) {
                double amount = Double.parseDouble(input);
                balance += amount;
                JOptionPane.showMessageDialog(this, "₹" + amount + " deposited successfully!");
            }
        } else if (command.equals("Withdraw")) {
            String input = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
            if (input != null) {
                double amount = Double.parseDouble(input);
                if (amount <= balance) {
                    balance -= amount;
                    JOptionPane.showMessageDialog(this, "₹" + amount + " withdrawn successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (command.equals("Exit")) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ATMSimulation().setVisible(true));
    }
}
