package isp.lab2.Exercise4StringSearch;

import java.util.Scanner;

public class Exercise4StringSearch {

    /**

     Identifică toate string-urile care conțin sub-sirul căutat.*/
    public static String[] searchSubstrings(String input, String substring) {
        String[] splitInput = input.split(",");


        int count = 0;
        for (String s : splitInput) {
            if (s.contains(substring)) {
                count++;
            }
        }


        String[] result = new String[count];
        int index = 0;
        for (String s : splitInput) {
            if (s.contains(substring)) {
                result[index++] = s;
            }
        }

        return result;
    }

    public static String readFromConsole(String suffix) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter " + suffix + ":");
        return scanner.nextLine();
    }

    public static void main(String[] args) {

        String input = readFromConsole("all the strings separated by comma");
        String substring = readFromConsole("the substring to search for");

        String[] result = searchSubstrings(input, substring);

        if (result.length > 0) {
            System.out.println("Found strings:");
            for (String string : result) {
                System.out.println(string);
            }
        } else {
            System.out.println("No strings found containing: " + substring);
        }
    }
}