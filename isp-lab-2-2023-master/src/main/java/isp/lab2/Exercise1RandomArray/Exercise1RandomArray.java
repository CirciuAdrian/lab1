package isp.lab2.Exercise1RandomArray;

import java.util.Random;

public class Exercise1RandomArray {

    public static int[] getArrayOfRandomNumbers(int n) {
        int[] array = new int[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(100); // numere random intre 0 si 99
        }

        return array;
    }

    public static int[] findMinAndMax(int[] array) {

        int min = array[0];
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }

            if (array[i] > max) {
                max = array[i];
            }
        }

        int[] result = new int[2];
        result[0] = min;
        result[1] = max;

        return result;
    }

    public static void main(String[] args) {

        Random random = new Random();

        // genereaza numar random intre 10 si 100
        int size = random.nextInt(91) + 10;

        int[] a = getArrayOfRandomNumbers(size);

        int[] mm = findMinAndMax(a);

        System.out.println("Min is:" + mm[0] + " Max is:" + mm[1]);
    }
}
