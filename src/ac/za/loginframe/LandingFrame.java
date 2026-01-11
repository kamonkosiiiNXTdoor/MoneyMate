package ac.za.loginframe;

import ac.za.userframe.UserFrame;
import javax.swing.*;
import java.awt.*;

public class LandingFrame extends JFrame {

    private boolean darkMode = UserFrame.isDarkMode();

    public LandingFrame() {
        setTitle("Welcome to MoneyMate");
        setSize(500, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== Main Gradient Background =====
        JPanel mainContent = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (darkMode) {
                    g2d.setPaint(new GradientPaint(0, 0, new Color(20, 20, 20), 0, getHeight(), new Color(45, 45, 45)));
                } else {
                    g2d.setPaint(new GradientPaint(0, 0, new Color(0, 40, 80), 0, getHeight(), new Color(0, 120, 200)));
                }
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        setContentPane(mainContent);

        // ===== Hero Section =====
        JPanel hero = new JPanel();
        hero.setOpaque(false);
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 20));

        // ===== Custom MM Logo =====
        JLabel logoLabel = new JLabel("MM", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Font font = new Font("Segoe UI", Font.BOLD, 60);
                g2d.setFont(font);

                GradientPaint gp = new GradientPaint(0, 0,
                        darkMode ? new Color(80, 200, 255) : new Color(0, 180, 255),
                        0, getHeight(), darkMode ? new Color(0, 150, 200) : new Color(0, 120, 200));
                g2d.setPaint(gp);

                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), x, y);
                g2d.dispose();
            }
        };
        logoLabel.setPreferredSize(new Dimension(110, 110));
        logoLabel.setMaximumSize(new Dimension(110, 110));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setBorder(BorderFactory.createLineBorder(darkMode ? Color.GRAY : new Color(0, 180, 255), 2));

        JLabel welcomeTxt = new JLabel("MoneyMate", SwingConstants.CENTER);
        welcomeTxt.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeTxt.setForeground(Color.WHITE);
        welcomeTxt.setAlignmentX(Component.CENTER_ALIGNMENT);

        hero.add(logoLabel);
        hero.add(Box.createVerticalStrut(15));
        hero.add(welcomeTxt);
        mainContent.add(hero);

        // ===== Description =====
        JPanel descPanel = new JPanel();
        descPanel.setOpaque(false);
        descPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 20, 60));

        JLabel description = new JLabel("<html><div style='text-align: center; color: #E0E0E0;'>"
                + "Experience the next generation of smart finance. <br>"
                + "Manage your money with bank-grade security, instant transfers, "
                + "and zero hidden fees. <br>Designed for your lifestyle, built for your future."
                + "</div></html>");
        description.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        descPanel.add(description);
        mainContent.add(descPanel);

        // ===== Action Buttons =====
        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.setLayout(new BoxLayout(actions, BoxLayout.Y_AXIS));
        actions.setBorder(BorderFactory.createEmptyBorder(10, 80, 20, 80));

        JButton toSignup = createRoundedButton("GET STARTED", new Color(0, 180, 255), Color.WHITE);
        JButton toLogin = createRoundedButton(
                "SIGN IN",
                darkMode ? new Color(255, 255, 255, 20) : new Color(255, 255, 255, 50),
                Color.WHITE
        );

        actions.add(toSignup);
        actions.add(Box.createVerticalStrut(15));
        actions.add(toLogin);
        mainContent.add(actions);

        // ===== Info Cards =====
        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 30, 20));

        infoPanel.add(createInfoCard("SECURE", "Encrypted", new Color(0, 180, 255)));
        infoPanel.add(createInfoCard("INSTANT", "PayShap", new Color(255, 200, 0)));
        infoPanel.add(createInfoCard("LOCAL", "SARB Reg", new Color(0, 255, 180)));

        mainContent.add(infoPanel);

        // ===== Navigation =====
        toLogin.addActionListener(e -> { 
            new LogInFrame();
            dispose(); 
        });
        
        toSignup.addActionListener(e -> {
            new SignUpFrame();
            dispose();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createRoundedButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setUI(new RoundedButtonUI(bg, fg));
        return btn;
    }

    private JPanel createInfoCard(String title, String desc, Color color) {
        JPanel card = new JPanel();
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 40), 1),
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));

        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setForeground(color);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel d = new JLabel(desc, SwingConstants.CENTER);
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        d.setForeground(Color.WHITE);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(t);
        card.add(Box.createVerticalStrut(3));
        card.add(d);
        return card;
    }

    private static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        private final Color bg;
        private final Color fg;
        public RoundedButtonUI(Color bg, Color fg) { this.bg = bg; this.fg = fg; }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(b.getModel().isRollover() ? bg.brighter() : bg);
            g2.fillRoundRect(0, 0, b.getWidth(), b.getHeight(), 25, 25);
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(fg);
            g2.drawString(b.getText(),
                    (b.getWidth() - fm.stringWidth(b.getText())) / 2,
                    (b.getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g2.dispose();
        }
    }

    private JPanel createInfoCard(String icon, String title, String desc, Color accent) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(255, 255, 255, 20));
        card.setOpaque(true);
        card.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        JLabel i = new JLabel(icon);
        i.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        i.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.setForeground(accent);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel d = new JLabel(desc);
        d.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        d.setForeground(Color.WHITE);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(i);
        card.add(Box.createVerticalStrut(5));
        card.add(t);
        card.add(Box.createVerticalStrut(2));
        card.add(d);

        return card;
    }
}
