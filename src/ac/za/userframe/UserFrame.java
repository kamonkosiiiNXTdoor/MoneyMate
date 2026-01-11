package ac.za.userframe;

import ac.za.loginframe.LandingFrame;
import ac.za.loginframe.LogInFrame;
import ac.za.model.Transaction;
import ac.za.util.BankData;
import ac.za.util.NotificationManager;
import ac.za.util.StatementPDFGenerator;
import ac.za.util.UserStore;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class UserFrame extends JFrame {

    private final List<Transaction> transactions = new ArrayList<>();
    private double balance;
    private String username;

    private JLabel balanceDisplay;
    private JTable transactionTable;
    private DefaultTableModel tableModel;

    private JPanel sidebar;
    private JPanel mainContent;
    private JPanel balanceCard;

    // Static variables for state persistence across the whole app
    private static boolean darkMode = false; 
    private static final Map<String, UserFrame> loggedInUsers = new HashMap<>();

    public UserFrame(String username) {
        this.username = username;
        loggedInUsers.put(username, this);

        setTitle("MoneyMate - Secure Portal");
        setSize(1100, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initSidebar();
        initMainContent();
        
        applyThemeColors();

        updateFromBankData();
        checkNotifications();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ================= PERSISTENCE & POPUP METHODS (REQUIRED) =================

    public static UserFrame getLoggedInUser(String username) { 
        return loggedInUsers.get(username); 
    }

    public void showPopupNotification(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(this, message, "New Notification", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    // ================= INIT COMPONENTS =================
    private void initSidebar() {
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(0, 30, 60));
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel logo = new JLabel("MoneyMate");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("USER: " + username.toUpperCase());
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLabel.setForeground(new Color(173, 181, 189));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(25));
        sidebar.add(userLabel);
        sidebar.add(Box.createVerticalStrut(40));

        JButton homeBtn = createMenuButton("Home Dashboard");
        JButton depositBtn = createMenuButton("Deposit Money");
        JButton transferBtn = createMenuButton("Transfer Funds");
        JButton sendCashBtn = createMenuButton("Send Cash Voucher");
        JButton statementBtn = createMenuButton("Get Statement (PDF)");
        JButton darkModeBtn = createMenuButton("Toggle Dark Mode");
        JButton logoutBtn = createMenuButton("Secure Logout");
        logoutBtn.setBackground(new Color(180, 0, 0));

        sidebar.add(homeBtn); sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(depositBtn); sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(transferBtn); sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(sendCashBtn); sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(statementBtn); sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(darkModeBtn);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logoutBtn);
        
        homeBtn.addActionListener(e -> {
            new LandingFrame();
            dispose();
        });
        depositBtn.addActionListener(e -> deposit());
        transferBtn.addActionListener(e -> transfer());
        sendCashBtn.addActionListener(e -> sendCash());
        statementBtn.addActionListener(e -> generateStatement());
        logoutBtn.addActionListener(e -> logout());
        darkModeBtn.addActionListener(e -> toggleDarkMode());

        add(sidebar, BorderLayout.WEST);
    }

    private void initMainContent() {
        mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(new Color(245, 247, 250));
        mainContent.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        add(mainContent, BorderLayout.CENTER);

        balanceCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if(darkMode) {
                    g2d.setPaint(new GradientPaint(0, 0, new Color(45, 45, 45), getWidth(), 0, new Color(20, 20, 20)));
                } else {
                    g2d.setPaint(new GradientPaint(0, 0, new Color(0, 102, 204), getWidth(), 0, new Color(0, 50, 150)));
                }
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        balanceCard.setLayout(new BorderLayout());
        balanceCard.setPreferredSize(new Dimension(0, 160));
        balanceCard.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel balTitle = new JLabel("TOTAL AVAILABLE BALANCE");
        balTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        balTitle.setForeground(new Color(200, 220, 255));

        balanceDisplay = new JLabel("R 0.00");
        balanceDisplay.setFont(new Font("Segoe UI", Font.BOLD, 48));
        balanceDisplay.setForeground(Color.WHITE);

        balanceCard.add(balTitle, BorderLayout.NORTH);
        balanceCard.add(balanceDisplay, BorderLayout.CENTER);
        mainContent.add(balanceCard, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setOpaque(false);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(35, 0, 0, 0));

        JLabel tableTitle = new JLabel("Recent Transactions");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(new Color(50, 50, 50));
        tablePanel.add(tableTitle, BorderLayout.NORTH);

        String[] cols = {"Type", "Details", "Amount", "Time"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        transactionTable = new JTable(tableModel);
        transactionTable.setRowHeight(45);
        transactionTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(transactionTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainContent.add(tablePanel, BorderLayout.CENTER);
    }

    // ================= THEME =================

    private void toggleDarkMode() {
        darkMode = !darkMode;
        applyThemeColors();
    }

    private void applyThemeColors() {
        Color sidebarBg = darkMode ? new Color(20, 20, 20) : new Color(0, 30, 60);
        Color mainBg = darkMode ? new Color(35, 35, 35) : new Color(245, 247, 250);
        Color tableHeaderBg = darkMode ? new Color(60, 60, 60) : new Color(230, 230, 230);

        sidebar.setBackground(sidebarBg);
        mainContent.setBackground(mainBg);

        transactionTable.setBackground(darkMode ? new Color(45, 45, 45) : Color.WHITE);
        transactionTable.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        transactionTable.getTableHeader().setBackground(tableHeaderBg);
        transactionTable.getTableHeader().setForeground(darkMode ? Color.WHITE : Color.BLACK);

        balanceCard.repaint();
        SwingUtilities.updateComponentTreeUI(this);
    }

    // ================= BANKING LOGIC =================

    public void updateFromBankData() {
        balance = BankData.getBalance(username);
        transactions.clear();
        transactions.addAll(BankData.getTransactions(username));
        if (balanceDisplay != null) balanceDisplay.setText("R " + String.format("%,.2f", balance));

        if (tableModel != null) {
            tableModel.setRowCount(0);
            for (int i = transactions.size() - 1; i >= 0; i--) {
                Transaction t = transactions.get(i);
                String prefix = (t.getType().contains("DEPOSIT") || t.getType().contains("RECEIVED")) ? "+ R " : "- R ";
                tableModel.addRow(new Object[]{
                        t.getType(), t.getDetails(),
                        prefix + String.format("%.2f", t.getAmount()),
                        new SimpleDateFormat("HH:mm").format(new Date())
                });
            }
        }
    }

    private void deposit() {
        String input = JOptionPane.showInputDialog(this, "Amount to deposit:");
        if (input != null && !input.isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    BankData.updateBalance(username, BankData.getBalance(username) + amount);
                    BankData.addTransaction(username, new Transaction("DEPOSIT", amount, "ATM Cash Deposit"));
                    updateFromBankData();
                }
            } catch (Exception e) { JOptionPane.showMessageDialog(this, "Invalid entry."); }
        }
    }

    private void transfer() {
        String[] accounts = {"Savings", "Cheque", "Investment"};
        String target = (String) JOptionPane.showInputDialog(this, "Select target account:", "Internal Transfer",
                JOptionPane.PLAIN_MESSAGE, null, accounts, accounts[0]);
        if (target != null) {
            String input = JOptionPane.showInputDialog(this, "Amount:");
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0 && amount <= balance) {
                    BankData.updateBalance(username, balance - amount);
                    BankData.addTransaction(username, new Transaction("TRANSFER", amount, "To " + target + " account"));
                    updateFromBankData();
                } else { JOptionPane.showMessageDialog(this, "Insufficient funds."); }
            } catch (Exception e) { }
        }
    }

    private void sendCash() {
        String recipient = JOptionPane.showInputDialog(this, "Recipient Username:");
        if (recipient != null && UserStore.userExists(recipient)) {
            String input = JOptionPane.showInputDialog(this, "Amount:");
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0 && amount <= balance) {
                    int voucher = 100000 + new Random().nextInt(900000);
                    BankData.updateBalance(username, balance - amount);
                    BankData.addTransaction(username, new Transaction("SEND CASH", amount, "Voucher to " + recipient));

                    BankData.updateBalance(recipient, BankData.getBalance(recipient) + amount);
                    BankData.addTransaction(recipient, new Transaction("RECEIVED CASH", amount, "From " + username));

                    NotificationManager.addNotification(recipient, "R" + amount + " received from " + username);
                    updateFromBankData();
                    JOptionPane.showMessageDialog(this, "Success! Voucher: " + voucher);
                }
            } catch (Exception e) { }
        } else if (recipient != null) {
            JOptionPane.showMessageDialog(this, "User not found.");
        }
    }

    private void generateStatement() {
        if (transactions.isEmpty()) return;
        StatementPDFGenerator.generate(username, balance, transactions);
        JOptionPane.showMessageDialog(this, "Statement saved to PDF.");
    }

    private void logout() {
        loggedInUsers.remove(username);
        dispose();
        new LogInFrame();
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(0, 51, 102));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(btn.getBackground().brighter());
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(darkMode ? new Color(0,102,204) : new Color(0,51,102));
            }
        });
        return btn;
    }

    private void checkNotifications() {
        List<String> notes = NotificationManager.getNotifications(username);
        if (notes != null && !notes.isEmpty()) {
            StringBuilder sb = new StringBuilder("New Activity:\n");
            for (String n : notes) sb.append("• ").append(n).append("\n");
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, sb.toString()));
        }
    }
}
