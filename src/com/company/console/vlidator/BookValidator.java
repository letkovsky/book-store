package com.company.console.vlidator;

public class BookValidator {

    public static boolean validTitle(String title) {
        return title.length() > 2;
    }

    public static boolean validDescription(String title) {
        return title.length() > 2;
    }

    public static boolean validPrice(int price) {
        return price > 0;
    }

}
