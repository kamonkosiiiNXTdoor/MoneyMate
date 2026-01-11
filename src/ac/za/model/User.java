package ac.za.model;

import java.io.Serializable;
import java.util.Date;

public class User implements Serializable {
    private String username;
    private String password;
    private String email;
    private int kycLevel; // 1 = Basic, 2 = Verified
    private String profilePicturePath;
    private Date dateJoined;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.email = "Not set";
        this.kycLevel = 1;
        this.dateJoined = new Date();
    }

    // Getters and Setters
    public String getUsername() { 
        return username; 
    }
    
    public String getPassword() { 
        return password; 
    }
    
    public void setPassword(String password) { 
        this.password = password;
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public int getKycLevel() { 
        return kycLevel; 
    }
    
    public void setKycLevel(int kycLevel) { 
        this.kycLevel = kycLevel; 
    }
    
    public String getProfilePicturePath() { 
        return profilePicturePath; 
    }
    
    public void setProfilePicturePath(String path) {
        this.profilePicturePath = path; 
    }
    
    public String getKycStatusText() {
        return (kycLevel >= 2) ? "TIER 2 (VERIFIED)" : "TIER 1 (BASIC)";
    }
}