package client;

public class UserSession {
    private static String username;

    public static void setUser(String name) {
        username = name;
    }

    public static String getUsername() {
        return username;
    }
}