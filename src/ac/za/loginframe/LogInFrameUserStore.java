package ac.za.loginframe;

import java.util.HashMap;

public class LogInFrameUserStore {

    private static final HashMap<String, String> users = new HashMap<>();

    static {
        users.put("Kamo", "1234");
        users.put("Admin", "0000");
        users.put("Alice", "1111");
        users.put("Bob", "2222");
    }

    public static boolean validate(String user, String pass) {
        return users.containsKey(user) && users.get(user).equals(pass);
    }

    public static boolean userExists(String user) {
        return users.containsKey(user);
    }

    public static void addUser(String user, String pass) {
        users.put(user, pass);
    }
}
