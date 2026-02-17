package com.cherepanov.lection_2;

public class Constants {

    public final static String MENU_OPTION_FOR_DIVISION_OF_NUMBERS = "opt_1";
    public final static String MENU_OPTION_FOR_PRIME_NUMBERS = "opt_2";
    public final static String MENU_OPTION_FOR_FACTORIAL = "opt_3";
    public final static String MENU_OPTION_FOR_EXIT = "opt_4";

    public final static String MENU_OPTIONS = String.format("%s. Calculate number of division for number.\n" +
            "%s. Calculate is number prime.\n" +
            "%s. Calculate factorial of number.\n" +
            "%s. Exit", MENU_OPTION_FOR_DIVISION_OF_NUMBERS, MENU_OPTION_FOR_PRIME_NUMBERS, MENU_OPTION_FOR_FACTORIAL, MENU_OPTION_FOR_EXIT);
}
