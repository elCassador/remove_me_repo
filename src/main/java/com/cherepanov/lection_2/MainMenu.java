package com.cherepanov.lection_2;

import java.util.List;
import java.util.Scanner;

public class MainMenu {

    public void simulateMainMenu() {
        DivisionNumbers divisionNumbers = new DivisionNumbers();
        String consoleInput;
        int inputNumber;
        Scanner scanner = new Scanner(System.in);
        List<String> allowedNumbers = List.of(Constants.MENU_OPTION_FOR_DIVISION_OF_NUMBERS, Constants.MENU_OPTION_FOR_PRIME_NUMBERS,
                Constants.MENU_OPTION_FOR_FACTORIAL, Constants.MENU_OPTION_FOR_EXIT);

        while (true) {
            System.out.println(Constants.MENU_OPTIONS);

            System.out.println("Choose your option: ");
//            consoleInput = Integer.parseInt(scanner.nextLine());
            consoleInput = scanner.nextLine();

            if (!allowedNumbers.contains(consoleInput)) {
                System.out.println("Invalid input.");
                continue;
            }

            if (consoleInput == Constants.MENU_OPTION_FOR_EXIT) {
                System.out.println("Good bie!");
                return;
            }

            System.out.println("Enter number under investigation: ");
            inputNumber = Integer.parseInt(scanner.nextLine());

            switch (consoleInput) {
                case Constants.MENU_OPTION_FOR_DIVISION_OF_NUMBERS:
                    System.out.println(divisionNumbers.countDivisionNumbers(inputNumber));
                    break;
                case Constants.MENU_OPTION_FOR_PRIME_NUMBERS:
                    System.out.println(divisionNumbers.isPrime(inputNumber));
                    break;
                case Constants.MENU_OPTION_FOR_FACTORIAL:
                    System.out.println(divisionNumbers.calculateFactorial(inputNumber));
                    break;
            }
        }
    }
}
