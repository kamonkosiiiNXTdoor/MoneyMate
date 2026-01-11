package ac.za.loginframe;

import ac.za.userframe.UserFrame;
import ac.za.util.ForgotInfoFrame;
import ac.za.util.LoginGuard;
import ac.za.util.UserStore;

import javax.swing.*;
import java.awt.*;

public class LogInFrame extends JFrame {

    private JTextField usernameTxt;
    private JTextField passwordTxt; 
    private JButton loginBtn;
    private JPanel card;
    private JLabel heading;
    
    // Check global state
    private boolean darkMode = UserFrame.isDarkMode();

    public LogInFrame() {
        setTitle("MoneyMate - Login");
        setSize(450, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== Background with Theme-Aware Gradient =====
        JPanel mainContent = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (darkMode) {
                    g2d.setPaint(new GradientPaint(
                            0, 0, new Color(20, 20, 20),
                            0, getHeight(), new Color(40, 40, 40)
                    ));
                } else {
                    g2d.setPaint(new GradientPaint(
                            0, 0, new Color(0, 45, 90),
                            0, getHeight(), new Color(0, 100, 180)
                    ));
                }
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainContent.setLayout(new BorderLayout());
        setContentPane(mainContent);

        // ===== Header =====
        heading = new JLabel("MoneyMate", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 36));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));
        add(heading, BorderLayout.NORTH);

        // ===== The Login Card =====
        card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        
        // Apply Dark/Light Card Colors
        if (darkMode) {
            card.setBackground(new Color(60, 60, 60));
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(35, 35, 35, 35)
            ));
        } else {
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(35, 35, 35, 35));
        }
        
        card.setPreferredSize(new Dimension(380, 460));
        card.setMaximumSize(new Dimension(380, 460));

        // --- Username ---
        card.add(label("Username"));
        card.add(Box.createVerticalStrut(8));
        usernameTxt = new JTextField();
        styleTextField(usernameTxt);
        addPlaceholder(usernameTxt, "Enter username");
        card.add(usernameTxt);

        card.add(Box.createVerticalStrut(20));

        // --- Password ---
        card.add(label("Password"));
        card.add(Box.createVerticalStrut(8));
        passwordTxt = new JTextField();
        styleTextField(passwordTxt);
        addPlaceholder(passwordTxt, "Enter password");
        card.add(passwordTxt);

        card.add(Box.createVerticalStrut(30));

        // --- Login Button ---
        loginBtn = new JButton("LOG IN");
        styleButton(loginBtn, new Color(0, 120, 215)); // slightly softer blue
        card.add(loginBtn);

        card.add(Box.createVerticalStrut(12));

        // --- Sign Up Button ---
        JButton signupBtn = new JButton("Sign Up");
        styleButton(
                signupBtn,
                darkMode ? new Color(60, 160, 100) : new Color(40, 167, 69)
        );
        card.add(signupBtn);

        card.add(Box.createVerticalStrut(20));

       // --- Forgot info ---
        JButton forgotInfoBtn = new JButton("Forgot info?");
        forgotInfoBtn.setBorderPainted(false);
        forgotInfoBtn.setContentAreaFilled(false);
        forgotInfoBtn.setForeground(darkMode ? Color.LIGHT_GRAY : Color.GRAY);
        forgotInfoBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotInfoBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        forgotInfoBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // The Link Logic
        forgotInfoBtn.addActionListener(e -> {
            // Open the new frame
            ForgotInfoFrame forgotFrame = new ForgotInfoFrame();
            forgotFrame.setVisible(true); 

            // Close the current login frame
            this.dispose();
        });

        card.add(forgotInfoBtn);

        // Centering the Card
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(card, new GridBagConstraints());
        add(centerWrapper, BorderLayout.CENTER);

        // ===== Actions =====
        loginBtn.addActionListener(e -> login());
        signupBtn.addActionListener(e -> {
            new SignUpFrame();
            this.dispose();
        });
        
        


        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(darkMode ? Color.WHITE : new Color(70, 70, 70));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void styleTextField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setPreferredSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        Color bg = darkMode ? new Color(45, 45, 45) : Color.WHITE;
        Color border = darkMode ? new Color(80, 80, 80) : new Color(220, 220, 220);
        Color text = darkMode ? Color.WHITE : Color.BLACK;

        field.setBackground(bg);
        field.setForeground(text);
        field.setCaretColor(text);
        
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
    }

    private void addPlaceholder(JTextField field, String text) {
        if (field.getText().isEmpty()) {
            field.setText(text);
            field.setForeground(Color.GRAY);
        }
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(text)) {
                    field.setText("");
                    field.setForeground(darkMode ? Color.WHITE : Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(text);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    private void login() {
        String user = usernameTxt.getText().trim();
        String pass = new String(passwordTxt.getText());

        if (LoginGuard.isLocked(user)) {
            JOptionPane.showMessageDialog(
                    this,
                    "ACCOUNT LOCKED: Too many failed attempts.",
                    "Security Alert",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (UserStore.validate(user, pass)) {
            LoginGuard.resetAttempts(user);
            new UserFrame(user);
            dispose();
        } else {
            LoginGuard.recordFailure(user);
            int remaining = LoginGuard.getRemainingAttempts(user);
            if (remaining > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid credentials. " + remaining + " attempts left."
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Account locked due to security policy.",
                        "Security Alert",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
