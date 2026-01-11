package ac.za.model;

import java.io.Serializable;
import java.util.Date;

// Adding Serializable allows this object to be saved to disk by BankData
public class Transaction implements Serializable {
    private String type;
    private double amount;
    private String details;
    private Date date;

    public Transaction(String type, double amount, String details) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.date = new Date();
    }

    // ===== Getters =====
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDetails() { return details; }
    public Date getDate() { return date; }

    /**
     * This is the method your UserFrame is looking for!
     * It maps "Description" in the UI to "details" in the code.
     */
    public String getDescription() { 
        return details; 
    }

    @Override
    public String toString() {
        return "[" + new java.text.SimpleDateFormat("HH:mm:ss").format(date) + "] " +
                type + " | R " + String.format("%.2f", amount) + " | " + details;
    }
}