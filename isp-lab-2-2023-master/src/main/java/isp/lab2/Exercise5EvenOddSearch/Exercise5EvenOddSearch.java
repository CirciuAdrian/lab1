package isp.lab2.Exercise5EvenOddSearch;

public class Exercise5EvenOddSearch {

    public static int[] findEvenOdd(String input) {

        String[] numbers = input.split(",");

        int largestEven = Integer.MIN_VALUE;
        int largestEvenPos = -1;

        int smallestOdd = Integer.MAX_VALUE;
        int smallestOddPos = -1;

        for (int i = 0; i < numbers.length; i++) {

            int value = Integer.parseInt(numbers[i]);

            if (value % 2 == 0) { // even
                if (value > largestEven) {
                    largestEven = value;
                    largestEvenPos = i;
                }
            } else { // odd
                if (value < smallestOdd) {
                    smallestOdd = value;
                    smallestOddPos = i;
                }
            }
        }

        if (largestEvenPos == -1) {
            System.out.println("No even numbers found");
        }

        if (smallestOddPos == -1) {
            System.out.println("No odd numbers found");
        }

        return new int[]{largestEven, largestEvenPos, smallestOdd, smallestOddPos};
    }

    public static void main(String[] args) {
        String input = "1,2,3,4,5,6,7,8,9,10";

        int[] result = findEvenOdd(input);

        System.out.println("Largest even: " + result[0] + " at position " + result[1]);
        System.out.println("Smallest odd: " + result[2] + " at position " + result[3]);
    }
}