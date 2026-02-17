package com.cherepanov.lection_2;

public class Arrays2DOperations {

    public void operationDemonstration() {
        String[][] array2D = {
                {"AA", "BB", "A1"},
                {"1A", "1B", "1C"},
                {"11", "22", "33"}
        };

        System.out.println(array2D[1][1]);

        String[] array1D = {"AA", "BB", "CC"};

        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                System.out.println(array2D[i][j]);
            }
        }
    }
}
