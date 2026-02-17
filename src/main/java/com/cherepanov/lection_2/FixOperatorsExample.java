package com.cherepanov.lection_2;

public class FixOperatorsExample {

    public void badAglyExample() {
        int count = 0;

        for (int i = 1; i <= 1000; i++) {

            if (!(i % 3 == 0 || i % 5 == 0)) {
                continue;
            }

            if (i % 15 == 0) {
                continue;
            }

            int sumOfDigits = 0;
            int temp = i;

            while (temp > 0) {
                sumOfDigits += temp % 10;
                temp /= 10;
            }

            if (sumOfDigits % 2 != 0) {
                continue;
            }

            boolean isPrime = true;

            if (i < 2) {
                isPrime = false;
            } else {
                for (int j = 2; j <= i / 2; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                continue;
            }

            System.out.println(i);
            count++;
        }

        System.out.println("Count = " + count);
    }

    public void newPrettyMethod() {
        int count = 0;

        for (int i = 1; i <= 1000; i++) {
            if (!isDivideBy3or5(i)) {
                continue;
            }

            if (isDividedBy15(i)) {
                continue;
            }

            if (!isSumOfDigitNumberIsOdd(i)) {
                continue;
            }

            if (isPrime(i)) {
                continue;
            }

            System.out.println(i);
            count++;
        }

        System.out.println("Count = " + count);
    }

    private boolean isDivideBy3or5(int investigatedNumber) {
        return (investigatedNumber % 3 == 0 || investigatedNumber % 5 == 0);
    }

    private boolean isDividedBy15(int investigatedNumber) {
        return (investigatedNumber % 15 == 0);
    }

    private boolean isSumOfDigitNumberIsOdd(int investigatedNumber) {
        int sumOfDigits = 0;
        int temp = investigatedNumber;

        while (temp > 0) {
            sumOfDigits += temp % 10;
            temp /= 10;
        }

        return sumOfDigits % 2 == 0;
    }

    private boolean isPrime(int investigatedNumber) {
        for (int i = 2; i < investigatedNumber; i++) {
            if (investigatedNumber % i == 0) {
                return false;
            }
        }

        return true;
    }
}
