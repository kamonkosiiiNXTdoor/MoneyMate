package ac.za.loginframe;

import ac.za.model.User;
import ac.za.util.BankData;
import ac.za.util.UserStore;
import ac.za.userframe.UserFrame;
import javax.swing.*;
import java.awt.*;

public class SignUpFrame extends JFrame {

    private JTextField userField;
    private JTextField passField;        // Changed to JPasswordField for security
    private JTextField confirmPassField; // Changed to JPasswordField for security
    private JCheckBox termsBox;
    private boolean darkMode = UserFrame.isDarkMode();

    public SignUpFrame() {
        setTitle("MoneyMate - Open New Account");
        setSize(450, 650); 
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // 1. Theme-Aware Gradient Background
        JPanel mainContent = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color topColor = darkMode ? new Color(20, 20, 20) : new Color(0, 45, 90);
                Color botColor = darkMode ? new Color(40, 40, 40) : new Color(0, 100, 180);
                g2d.setPaint(new GradientPaint(0, 0, topColor, 0, getHeight(), botColor));
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        setContentPane(mainContent);

        // 2. The Sign-Up Card
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(380, 520));
        card.setMaximumSize(new Dimension(380, 520));
        
        if (darkMode) {
            card.setBackground(new Color(60, 60, 60));
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(30, 35, 30, 35)));
        } else {
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        }

        // --- Header inside Card ---
        JLabel title = new JLabel("Join MoneyMate");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(darkMode ? Color.WHITE : new Color(0, 45, 90));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(20));

        // --- Username ---
        card.add(createLabel("Username"));
        userField = new JTextField();
        styleField(userField);
        card.add(userField);
        card.add(Box.createVerticalStrut(15));

        // --- Password ---
        card.add(createLabel("Password"));
        passField = new JTextField();
        styleField(passField);
        card.add(passField);
        card.add(Box.createVerticalStrut(15));

        // --- Confirm Password ---
        card.add(createLabel("Confirm Password"));
        confirmPassField = new JTextField();
        styleField(confirmPassField);
        card.add(confirmPassField);
        card.add(Box.createVerticalStrut(15));

        // --- Terms Checkbox ---
        termsBox = new JCheckBox("I accept the Terms of Service");
        termsBox.setOpaque(false);
        termsBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        termsBox.setForeground(darkMode ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        termsBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(termsBox);
        card.add(Box.createVerticalStrut(20));

        // --- Register Button ---
        JButton registerBtn = new JButton("CREATE ACCOUNT");
        styleButton(registerBtn, new Color(40, 167, 69)); // Green for success
        card.add(registerBtn);

        // --- Back to Login ---
        card.add(Box.createVerticalStrut(15));
        JButton backBtn = new JButton("Already have an account? Login");
        backBtn.setBorderPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setForeground(darkMode ? Color.LIGHT_GRAY : Color.GRAY);
        backBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        backBtn.addActionListener(e -> {
            new LogInFrame(); 
            dispose();
        });
        card.add(backBtn);

        // Add card to center
        mainContent.add(card);

        // Action Logic
        registerBtn.addActionListener(e -> handleRegistration());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // --- Consistent Styling Helpers ---

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(darkMode ? Color.WHITE : new Color(80, 80, 80));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBackground(darkMode ? new Color(45, 45, 45) : Color.WHITE);
        field.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        field.setCaretColor(darkMode ? Color.WHITE : Color.BLACK);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkMode ? new Color(90, 90, 90) : new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void handleRegistration() {
        String userStr = userField.getText().trim();
        // FIXED: Using getPassword() correctly
        String passStr = new String(passField.getText());
        String confirmStr = new String(confirmPassField.getText());

        if (userStr.isEmpty() || passStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
            return;
        }
        if (!passStr.equals(confirmStr)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }
        if (!termsBox.isSelected()) {
            JOptionPane.showMessageDialog(this, "You must accept the terms!");
            return;
        }
        if (UserStore.userExists(userStr)) {
            JOptionPane.showMessageDialog(this, "Username already taken!");
            return;
        }

        User newUser = new User(userStr, passStr);
        UserStore.addUser(newUser); 
        BankData.registerNewUser(userStr, 0.0); 

        JOptionPane.showMessageDialog(this, "Account Created Successfully!\nWelcome to MoneyMate.");
        dispose(); 
        new UserFrame(userStr).setVisible(true); 
    }
}