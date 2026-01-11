/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ac.za.adminframe;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("NKOSI BANK - ADMIN PANEL");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("ADMIN DASHBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        add(title, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setText("""
        ADMIN FEATURES:
        - View all users
        - Monitor transactions
        - Freeze accounts
        - System logs
        """);

        add(new JScrollPane(area), BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
