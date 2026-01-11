package ac.za.util;

import ac.za.model.Transaction;
import java.util.*;

public class BankData {

    private static final Map<String, Double> balances = new HashMap<>();
    private static final Map<String, List<Transaction>> transactions = new HashMap<>();

    // Initialize default users
    static {
        registerNewUser("Kamo", 5000.00);
        registerNewUser("Admin", 0.00);
        registerNewUser("User1", 0.00);
        registerNewUser("User2", 0.00);
    }

    /**
     * This is crucial for Fintech! 
     * When a user signs up, call this to set up their "Bank Vault".
     */
    public static void registerNewUser(String username, double startingBalance) {
        if (!balances.containsKey(username)) {
            balances.put(username, startingBalance);
            transactions.put(username, new ArrayList<>());
        }
    }

    public static double getBalance(String username) {
        // If a new user from SignUpFrame logs in, ensure they have a balance entry
        return balances.getOrDefault(username, 0.0);
    }

    public static void updateBalance(String username, double newBalance) {
        balances.put(username, newBalance);
    }

    public static List<Transaction> getTransactions(String username) {
        // computeIfAbsent is great—it creates a new list if the user is new!
        return transactions.computeIfAbsent(username, k -> new ArrayList<>());
    }

    public static void addTransaction(String username, Transaction t) {
        getTransactions(username).add(t);
    }
}