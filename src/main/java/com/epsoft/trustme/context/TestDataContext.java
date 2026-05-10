package com.epsoft.trustme.context;

public class TestDataContext {

    private static final ThreadLocal<String> username = new ThreadLocal<>();
    private static final ThreadLocal<String> password  = new ThreadLocal<>();

    public static void setUsername(String value) {
        username.set(value);
    }

    public static void setPassword(String value) {
        password.set(value);
    }

    public static String getUsername() {
        String val = username.get();
        if (val == null) {
            throw new RuntimeException("Username not set in TestDataContext!");
        }
        return val;
    }

    public static String getPassword() {
        String val = password.get();
        if (val == null) {
            throw new RuntimeException("Password not set in TestDataContext!");
        }
        return val;
    }

    /**
     * Call in @After to prevent memory leaks in parallel execution
     */
    public static void clear() {
        username.remove();
        password.remove();
    }
}