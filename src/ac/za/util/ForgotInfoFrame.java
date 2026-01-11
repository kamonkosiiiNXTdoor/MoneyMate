package ac.za.util;

import ac.za.loginframe.LogInFrame;
import ac.za.userframe.UserFrame;
import javax.swing.*;
import java.awt.*;

public class ForgotInfoFrame extends JFrame {

    public JTextField emailTxt, verifyTxt;
    private JButton sendBtn, verifyBtn, backBtn;
    private boolean darkMode = UserFrame.isDarkMode();

    public ForgotInfoFrame() {
        setTitle("MoneyMate - Recover Account");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 1. Background Panel with Gradient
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

        // 2. The Card (Using BoxLayout for consistent vertical stacking)
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(380, 480));
        card.setMaximumSize(new Dimension(380, 480));
        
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
        JLabel title = new JLabel("Account Recovery");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(darkMode ? Color.WHITE : new Color(0, 45, 90));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(25));

        // --- Email Section ---
        card.add(createLabel("Email Address"));
        card.add(Box.createVerticalStrut(8));
        emailTxt = new JTextField();
        styleTextField(emailTxt);
        card.add(emailTxt);

        card.add(Box.createVerticalStrut(15));
        sendBtn = new JButton("SEND RECOVERY CODE");
        styleButton(sendBtn, new Color(0, 120, 215));
        card.add(sendBtn);

        card.add(Box.createVerticalStrut(25));
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        card.add(sep);
        card.add(Box.createVerticalStrut(25));

        // --- Verification Section ---
        card.add(createLabel("Verification Code"));
        card.add(Box.createVerticalStrut(8));
        verifyTxt = new JTextField();
        styleTextField(verifyTxt);
        card.add(verifyTxt);

        card.add(Box.createVerticalStrut(15));
        verifyBtn = new JButton("VERIFY CODE");
        styleButton(verifyBtn, new Color(40, 167, 69));
        card.add(verifyBtn);

        // --- Back Button ---
        card.add(Box.createVerticalStrut(20));
        backBtn = new JButton("← Back to Login");
        backBtn.setBorderPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setFocusPainted(false);
        backBtn.setForeground(darkMode ? Color.LIGHT_GRAY : Color.GRAY);
        backBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(backBtn);
        
        backBtn.addActionListener(e -> {
            new LogInFrame();
            dispose();
        });

        // Add card to centered GridBagLayout
        mainContent.add(card);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // --- Helpers to ensure perfect alignment ---

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(darkMode ? Color.WHITE : new Color(80, 80, 80));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void styleTextField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBackground(darkMode ? new Color(45, 45, 45) : Color.WHITE);
        field.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        field.setCaretColor(darkMode ? Color.WHITE : Color.BLACK);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkMode ? new Color(90, 90, 90) : new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}