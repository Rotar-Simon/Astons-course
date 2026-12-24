package org.example;

import java.util.Arrays;
import java.util.Random;


public class Main {

    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        twoNumbers();
        printOneNumber();
        integerNumber();
        methodEight();
        leapYear();
        methodTen();
        methodEleven();
        methodTwelve();
        methodThirteen();
        methodFourteen();
    }

    public static void printThreeWords() {
        String a = "Orange";
        String b = "Banana";
        String c = "Apple";
        System.out.println("Задание 1");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println("------------");
    } // Задание 1

    public static void checkSumSign() {
        Random random = new Random();
        int a = random.nextInt(20) - 10;
        int b = random.nextInt(20) - 10;
        int c = a + b;
        System.out.println("Задание 2");
        System.out.println(a + "+" + b + "=" + c);

        if (c >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
        System.out.println("------------");
    } // Задание 2

    public static void printColor() {
        Random random = new Random();
        int value = random.nextInt(200) - 75;
        System.out.println("Задание 3");
        System.out.println("value=" + value);

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
        System.out.println("------------");
    } // Задание 3

    public static void compareNumbers() {
        Random random = new Random();
        int a = random.nextInt(10) - 5;
        int b = random.nextInt(10) - 5;
        System.out.println("Задание 4");
        System.out.println("a=" + a);
        System.out.println("b=" + b);

        if (a >= b) {
            System.out.println("a>=b");
        } else {
            System.out.println("a<b");
        }
        System.out.println("------------");
    }// Задание 4

    public static void twoNumbers() {
        Random random = new Random();
        int a = random.nextInt(20), b = random.nextInt(20);
        System.out.println("Задание 5");
        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println(twoNum(a, b));
        System.out.println("------------");
    }// Задание 5

    public static boolean twoNum(int a, int b) {
        int c = a + b;
        return c >= 10 && c <= 20;
    }// Задание 5

    public static void printOneNumber() {
        Random random = new Random();
        int a = random.nextInt(10) - 5;
        System.out.println("Задание 6");
        System.out.println("a=" + a);
        oneNum(a);
    }// Задание 6

    public static void oneNum(int a) {
        if (a < 0) {
            System.out.println("Отрицательное число");
        } else {
            System.out.println("Положительное число");
        }
        System.out.println("------------");
    }// Задание 6

    public static void integerNumber() {
        Random random = new Random();
        int a = random.nextInt(10) - 5;
        System.out.println("Задание 7");
        System.out.println("a=" + a);
        System.out.println(intNum(a));
        System.out.println("------------");
    }// Задание 7

    public static boolean intNum(int a) {
        return a < 0;
    }//Задание 7

    public static void methodEight() {
        Random random = new Random();
        String a = "тест1";
        int b = random.nextInt(5) + 1;
        System.out.println("Задание 8");
        System.out.println("b=" + b);
        methodEightPlus(a, b);
    }// Задание 8

    public static void methodEightPlus(String a, int b) {
        for (int i = 0; i < b; i++) {
            System.out.println(a);
        }
        System.out.println("------------");
    }// Задание 8

    public static void leapYear() {
        Random random = new Random();
        int year = random.nextInt(3000);
        System.out.println("Задание 9");
        System.out.println("year = " + year);
        System.out.println(yearCount(year));
        System.out.println("------------");
    }// Задание 9

    public static boolean yearCount(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return false;
        } else {
            return false;
        }
    }// Задание 9

    public static void methodTen() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
        }
        System.out.println("Задание 10");
        System.out.println(Arrays.toString(arr));
        System.out.println("------------");
    }// Задание 10

    public static void methodEleven() {
        int[] arr = new int[101];
        for (int i = 0; i < 101; i++) {
            arr[i] = i;
        }
        System.out.println("Задание 11");
        System.out.println(Arrays.toString(arr));
        System.out.println("------------");
    }// Задание 11

    public static void methodTwelve() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] = arr[i] * 2;
            }
        }
        System.out.println("Задание 12");
        System.out.println(Arrays.toString(arr));
        System.out.println("------------");
    }// Задание 12

    public static void methodThirteen() {
        int counter = 1;
        int[][] table = new int[3][3];
        System.out.println("Задание 13");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j) {
                    table[i][j] = counter;
                } else if (i + j == 2) {
                    table[i][j] = counter;
                }
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("------------");
    }// Задание 13

    public static void methodFourteen() {
        int len = 6;
        String a = "initialValue";
        System.out.println("Задание 14");
        System.out.println(Arrays.toString(arcWarden(len, a)));
    }// Задание 14

    public static String[] arcWarden(int len, String a) {
        String[] arr = new String[len];
        Arrays.fill(arr, a);
        return arr;
    }// Задание 14
}
