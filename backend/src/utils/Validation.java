package utils;

public class Validation {

    // Validate Username
    public static boolean isValidUsername(String username) {

        return username != null &&
                username.length() >= 3;
    }

    // Validate Password
    public static boolean isValidPassword(String password) {

        return password != null &&
                password.length() >= 4;
    }

    // Validate Amount
    public static boolean isValidAmount(double amount) {

        return amount > 0;
    }
}