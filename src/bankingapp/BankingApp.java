package bankingapp;

import ac.za.loginframe.LandingFrame;
import ac.za.loginframe.LogInFrame;

import javax.swing.SwingUtilities;

public class BankingApp {
    public static void main(String[] args) {
       /* SwingUtilities.invokeLater(() -> {
            new LogInFrame(); // Opens login window
        });*/
       
        new LandingFrame();
       
    }
}
