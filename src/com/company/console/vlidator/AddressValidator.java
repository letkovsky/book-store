package com.company.console.vlidator;

public class AddressValidator {

    public static boolean validStreet(String street){
        return street.length() > 2;
    }

    public static boolean validHome(int home){
        return home > 0;
    }
}
