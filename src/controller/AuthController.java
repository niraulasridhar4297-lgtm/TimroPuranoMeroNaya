package controller;

public class AuthController {

    // Hardcoded credentials (later you can change / load from file)
    private final String adminUser = "admin";
    private final String adminPass = "admin123";

    private final String userUser = "user";
    private final String userPass = "user123";

    public boolean loginAsAdmin(String username, String password) {
        return username.equals(adminUser) && password.equals(adminPass);
    }

    public boolean loginAsUser(String username, String password) {
        return username.equals(userUser) && password.equals(userPass);
    }
}
