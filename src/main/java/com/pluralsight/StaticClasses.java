package com.pluralsight;

public class StaticClasses {
    public static void main(String[] args) {

        System.out.println(NameFormatter.format("Prefix FirstName MiddleName LastName, Suffix"));
        System.out.println(NameFormatter.format("Alwin Zhao"));
        System.out.println(NameFormatter.format("Mr. Alwin Zhao"));
        System.out.println(NameFormatter.format("Mr. JiaZheng Alwin Zhao, PHD"));

    }
}
