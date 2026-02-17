package com.cherepanov.lection3;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//        int primitive = 10;
//        int[] notPrimitive = {1, 2, 3, 4};
//        int[][][][] array4d = {{{{1, 2, 3}, {4, 5, 6}}, {{1, 2, 3}}, {{4, 5, 6}}}, {{{2, 5}}}};
//
//        for (int[][][] a : array4d) {
//            System.out.println();
//            for (int[][] b : a) {
//                for (int[] c : b) {
//                    for (int d : c) {
//                        System.out.print(d + " ");
//                    }
//                }
//            }
//        }
//
//        int[][] array2d = new int[][]{{1, 2, 3}, {4, 5, 6}};
//
//        int[][] image = new int[1920][1080];
//
//        for (int[] row : array2d) {
//            System.out.println();
//            for (int col : row) {
//                System.out.print(col + " ");
//            }
//        }
//        int row1col2 = array2d[1][2];
//
//        System.out.println();
//        System.out.println(row1col2);
//
//        OurOwnNotPrimitiveClass ourOwnNotPrimitiveClass = new OurOwnNotPrimitiveClass(
//                "Name",
//                1000,
//                new Role[]{new Role("Admin"), new Role("Manager")}
//        );
//
//        ourOwnNotPrimitiveClass.setRoleList(Arrays.asList(new Role("Admin"), new Role("Manager")));
//
//        System.out.println(isAdmin(ourOwnNotPrimitiveClass));
//        System.out.println(isAdminInList(ourOwnNotPrimitiveClass));
//        System.out.println(ourOwnNotPrimitiveClass);

        StringBuilder totalResult = new StringBuilder();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter message: ");
            String userInput = scanner.nextLine();

            if (userInput.equals("exit")) {
                break;
            } else {
                totalResult.append(userInput);
            }
        }

        System.out.println(totalResult);
    }

    public static void changePrimitiveDataType(int primitiveDataType) {
        primitiveDataType++;
    }

    public static void changeNotPrimitveDataType(int[] notPrimitveDataType) {
        notPrimitveDataType[0]++;
        notPrimitveDataType[4] = 10;
    }

    public static void changeNotPrimitveDataType(OurOwnNotPrimitiveClass notPrimitveDataType) {
        notPrimitveDataType.setAge(100);
        notPrimitveDataType.setName("AAAAAAA");

        Role[] roles = notPrimitveDataType.getRoles();
        roles[0] = new Role("NotAdmin");
        roles[1] = null;
    }

    public static boolean isAdmin(OurOwnNotPrimitiveClass ourOwnNotPrimitiveClass) {
        Role[] roles = ourOwnNotPrimitiveClass.getRoles();

        for (Role role : roles) {
            if (role.getName().equals("Admin")) {
                return true;
            }
        }

        return false;
    }

    public static boolean isAdminInList(OurOwnNotPrimitiveClass ourOwnNotPrimitiveClass) {
        return ourOwnNotPrimitiveClass.getRoleList().contains(new Role("Admin"));
    }
}
