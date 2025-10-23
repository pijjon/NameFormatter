package com.pluralsight;

import java.lang.reflect.Array;

public class NameFormatter {
    private NameFormatter() {
    }

    public static String format(String firstName, String lastName) {
        return lastName + ", " + firstName;
    }

    public static String format(String prefix,
                                String firstName,
                                String middleName,
                                String lastName,
                                String suffix) {
        return lastName + ", " + prefix + firstName + middleName + ", " + suffix;
    }

    public static String format(String fullName) {

        String[] parts = fullName.split(","); // parts = {"Prefix FirstName MiddleName LastName", "Suffix"}
        String suffix = "";
        String lastName;
        if (parts.length == 2) {
            System.out.println("reached");
            suffix = ", " + parts[1];
        }
        parts = parts[0].split(" "); // ex: parts = {"Prefix", "FirstName", "MiddleName", "LastName"}

        lastName = parts[parts.length - 1] + ", ";

        String restOfName = "";

        for (int i = 0; i < parts.length - 1; i++) {
            restOfName = restOfName.concat(parts[i] + " ");
        }

        restOfName = restOfName.trim();

        String output = lastName + restOfName + suffix;

        return output.trim();
    }
}
