package isp.lab2.Exercise2PrimeProduct;

import java.util.Scanner;

public class Exercise2PrimeProduct {

    /**
     * This method should return the product of prime numbers between n and m
     */
    public static long getPrimeProduct(int n, int m) {

        long product = 1;

        for (int i = n; i <= m; i++) {
            if (isPrime(i)) {
                product = product * i;
            }
        }

        return product;
    }

    /**
     * Method to check if a number is prime
     */
    public static boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * This method should read from the console a number
     */
    public static int readFromConsoleInt() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        return number;
    }

    public static void main(String[] args) {

        int n = readFromConsoleInt();
        int m = readFromConsoleInt();

        System.out.println("The product of prime numbers between " + n + " and " + m + " is: "
                + getPrimeProduct(n, m));
    }
}