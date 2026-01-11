package ac.za.util;

import ac.za.userframe.UserFrame;
import java.util.*;

public class NotificationManager {
    private static final Map<String, List<String>> notifications = new HashMap<>();

   public static synchronized void addNotification(String username, String message) {
    UserFrame userFrame = UserFrame.getLoggedInUser(username);

    if (userFrame != null) {
        // Option A: User is ONLINE - Show popup immediately
        userFrame.showPopupNotification(message);
        userFrame.updateFromBankData();
    } else {
        // Option B: User is OFFLINE - Store for next login
        notifications.computeIfAbsent(username, k -> new ArrayList<>()).add(message);
    }
}

    public static synchronized List<String> getNotifications(String username) {
        List<String> list = new ArrayList<>(notifications.getOrDefault(username, new ArrayList<>()));
        notifications.remove(username);
        return list;
    }
    
    
}