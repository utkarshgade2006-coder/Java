package com.viva.audit.context;

/** Holds the authenticated user for the current request/thread. Always clear it in finally blocks. */
public final class UserContext {
    private static final ThreadLocal<String> CURRENT_USER = new ThreadLocal<>();
    private UserContext() { }

    public static void setCurrentUser(String username) {
        CURRENT_USER.set(username == null || username.isBlank() ? "SYSTEM" : username);
    }

    public static String getCurrentUser() {
        String user = CURRENT_USER.get();
        return user == null ? "SYSTEM" : user;
    }

    public static void clear() {
        CURRENT_USER.remove();
    }
}
