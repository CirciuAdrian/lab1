package isp.lab2.Exercise6WordGuess;

import java.util.Scanner;

public class Exercise6WordGuess {

    /**
     * This method will return the positions of a character in a word
     */
    public static int[] getOccurrencePositions(char c, char[] word) {

        int count = 0;

        for (int i = 0; i < word.length; i++) {
            if (word[i] == c) {
                count++;
            }
        }

        int[] positions = new int[count];
        int index = 0;

        for (int i = 0; i < word.length; i++) {
            if (word[i] == c) {
                positions[index] = i;
                index++;
            }
        }

        return positions;
    }

    public static void main(String[] args) {

        char[] word = "computer".toCharArray();
        char[] guessed = new char[word.length];

        // initialize with '_'
        for (int i = 0; i < guessed.length; i++) {
            guessed[i] = '_';
        }

        boolean solved = false;
        Scanner scanner = new Scanner(System.in);

        int tries = 0;

        while (tries < 10 && !solved) {

            tries++;

            System.out.print("Current word: ");
            for (char c : guessed) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.println("Enter a letter: ");
            String letter = scanner.nextLine();

            // avoid crash if user presses enter without typing
            if (letter.isEmpty()) {
                System.out.println("Please enter a letter.");
                tries--;
                continue;
            }

            char c = letter.charAt(0);

            int[] occurrences = getOccurrencePositions(c, word);

            if (occurrences.length == 0) {
                System.out.println("Letter not found.");
            } else {
                System.out.println("Letter found at positions:");

                for (int pos : occurrences) {
                    guessed[pos] = c;
                    System.out.print(pos + " ");
                }
                System.out.println();
            }

            // check if solved
            solved = true;
            for (int i = 0; i < guessed.length; i++) {
                if (guessed[i] == '_') {
                    solved = false;
                    break;
                }
            }
        }

        System.out.println("\nGame finished.");
        System.out.println("The word was: " + new String(word));
        System.out.println("Number of tries: " + tries);

        scanner.close();
    }
}