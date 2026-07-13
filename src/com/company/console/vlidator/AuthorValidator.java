package com.company.console.vlidator;

public class AuthorValidator {

    public static boolean validName(String name) {
        return name.length() > 2;
    }

    public static boolean validDescription(String description) {
        return description.length() > 2;

    }
}
