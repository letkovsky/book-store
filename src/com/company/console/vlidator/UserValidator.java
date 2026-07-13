package com.company.console.vlidator;

public class UserValidator {
    public static boolean validName(String name) {
        return name.length() > 2;
    }

    public static boolean validLogin(String login) {
        return login.length() > 2;
    }

    public static boolean validPassword(String password) {
        return password.length() > 3;
    }
}
