package com.cherepanov.lection_2;

public class DivisionNumbers {

    public int countDivisionNumbers(int number) {
        int numberOfDivisions = 0;

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                numberOfDivisions++;
            }
        }

        return numberOfDivisions;
    }

    public boolean isPrime(int number) {
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public long calculateFactorial(int number) {
        long result = 1;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }
}
