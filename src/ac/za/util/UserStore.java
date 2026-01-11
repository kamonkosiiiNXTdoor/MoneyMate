package ac.za.util;

import ac.za.model.User;
import java.io.*;
import java.util.HashMap;

public class UserStore {
    private static final HashMap<String, String> users = new HashMap<>();
    private static HashMap<String, User> userProfiles = new HashMap<>();
    private static final String PROFILE_FILE = "user_profiles.dat";

    static {
        // Default Users
        users.put("Kamo", "1234");
        users.put("Admin", "0000");
        
        loadProfiles(); 
    }

    public static boolean validate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public static boolean userExists(String username) {
        return users.containsKey(username);
    }

    public static void addUser(User user) {
        users.put(user.getUsername(), user.getPassword());
        userProfiles.put(user.getUsername(), user);
        saveProfiles();
    }

    public static User getUserProfile(String username) {
        return userProfiles.get(username);
    }

    private static void saveProfiles() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PROFILE_FILE))) {
            oos.writeObject(userProfiles);
        } catch (IOException e) { e.printStackTrace(); }
    }

    private static void loadProfiles() {
        File file = new File(PROFILE_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            userProfiles = (HashMap<String, User>) ois.readObject();
            for (User u : userProfiles.values()) {
                users.put(u.getUsername(), u.getPassword());
            }
        } catch (Exception e) { System.out.println("Starting fresh profiles."); }
    }
}