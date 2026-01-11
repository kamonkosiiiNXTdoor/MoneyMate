package ac.za.util;

import ac.za.userframe.UserFrame;
import com.mysql.cj.protocol.Message;
import com.sun.jdi.connect.Transport;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Properties;
import java.util.Random;


public class ResetPasswordFrame extends JFrame {

    private JPasswordField passField, confirmPassField;
    private JButton resetBtn, backBtn;
    private boolean darkMode = UserFrame.isDarkMode();
    private String targetUser; 

    public ResetPasswordFrame(String username) {
        this.targetUser = username;
        setTitle("MoneyMate - Reset Password");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // --- 1. Background Gradient ---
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

        // --- 2. The Card ---
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(380, 420));
        
        if (darkMode) {
            card.setBackground(new Color(60, 60, 60));
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(30, 35, 30, 35)));
        } else {
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        }

        // --- UI Components ---
        card.add(createLabel("New Password"));
        passField = new JPasswordField();
        stylePasswordField(passField);
        card.add(passField);
        card.add(Box.createVerticalStrut(20));

        card.add(createLabel("Confirm New Password"));
        confirmPassField = new JPasswordField();
        stylePasswordField(confirmPassField);
        card.add(confirmPassField);
        card.add(Box.createVerticalStrut(30));

        // --- Update Button ---
        resetBtn = new JButton("UPDATE PASSWORD");
        styleButton(resetBtn, new Color(0, 120, 215));
        resetBtn.addActionListener(e -> handlePasswordUpdate());
        card.add(resetBtn);

        // --- Back Button ---
        card.add(Box.createVerticalStrut(15));
        backBtn = new JButton("← Go Back");
        backBtn.setBorderPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setForeground(darkMode ? Color.LIGHT_GRAY : Color.GRAY);
        backBtn.addActionListener(ev -> dispose());
        card.add(backBtn);

        mainContent.add(card);
        setLocationRelativeTo(null);
    }

    private void handlePasswordUpdate() {
        String newPass = new String(passField.getPassword());
        String confirmPass = new String(confirmPassField.getPassword());

        if (!newPass.equals(confirmPass) || newPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        // Database logic
        String url = "jdbc:mysql://localhost:3306/forgotpassjava";
        String dbUser = "root"; // Usually root
        String dbPass = "";     // Usually empty for XAMPP

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass)) {
            String query = "UPDATE forgotpassjava SET password = ? WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newPass);
            ps.setString(2, targetUser);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Success! Password updated.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "User not found.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        }
    }

    // --- Email Sending Method ---
    public void sendEmailCode(String recipientEmail, int code) {
        final String fromEmail = "kamonkosiii@gmail.com";
        final String appPassword = "xxxx xxxx xxxx xxxx"; // Change to your Gmail App Password

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        
    }

    // --- Styling Helpers ---
    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(darkMode ? Color.WHITE : new Color(80, 80, 80));
        return lbl;
    }

    private void stylePasswordField(JPasswordField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setBackground(darkMode ? new Color(45, 45, 45) : Color.WHITE);
        field.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkMode ? new Color(90, 90, 90) : new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
    }
}