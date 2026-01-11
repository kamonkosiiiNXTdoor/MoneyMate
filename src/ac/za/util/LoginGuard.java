package ac.za.util;

import java.util.HashMap;
import java.util.Map;

public class LoginGuard {
    private static final int MAX_ATTEMPTS = 3;
    private static final Map<String, Integer> failedAttempts = new HashMap<>();

    public static boolean isLocked(String username) {
        return failedAttempts.getOrDefault(username, 0) >= MAX_ATTEMPTS;
    }

    public static void recordFailure(String username) {
        int attempts = failedAttempts.getOrDefault(username, 0) + 1;
        failedAttempts.put(username, attempts);
    }

    public static void resetAttempts(String username) {
        failedAttempts.remove(username);
    }

    public static int getRemainingAttempts(String username) {
        return MAX_ATTEMPTS - failedAttempts.getOrDefault(username, 0);
    }
}