package ac.za.userframe;

import ac.za.util.NotificationManager;
import ac.za.util.UserStore;
import ac.za.model.User;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class KYCDialog extends JDialog {
    private String username;
    private JLabel statusLabel;

    public KYCDialog(JFrame parent, String username) {
        super(parent, "Identity Verification (KYC)", true);
        this.username = username;

        setSize(400, 300);
        setLayout(new BorderLayout());
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        JLabel info = new JLabel("<html><b>Step 1: Upload Government ID</b><br>Please select a clear photo of your ID or Passport.</html>");
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        statusLabel = new JLabel("No file selected");
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton uploadBtn = new JButton("Select ID File");
        uploadBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton submitBtn = new JButton("Submit for Review");
        submitBtn.setBackground(new Color(40, 167, 69));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setEnabled(false);
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // --- Action Logic ---
        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                statusLabel.setText("Selected: " + selectedFile.getName());
                statusLabel.setForeground(new Color(0, 102, 204));
                submitBtn.setEnabled(true);
            }
        });

        submitBtn.addActionListener(e -> processVerification());

        panel.add(info);
        panel.add(Box.createVerticalStrut(20));
        panel.add(uploadBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(30));
        panel.add(submitBtn);

        add(panel, BorderLayout.CENTER);
    }

    private void processVerification() {
        // Update the User object in UserStore
        User user = UserStore.getUserProfile(username);
        if (user != null) {
            user.setKycLevel(2); // Level 2 = Verified
            UserStore.addUser(user); // Save updated profile
        }

        JOptionPane.showMessageDialog(this, "Verification Documents Uploaded!\nOur team will review them shortly.", "Success", JOptionPane.INFORMATION_MESSAGE);
        
       
        NotificationManager.addNotification(username, "Your ID verification is successful.");
        
        dispose();
    }
}