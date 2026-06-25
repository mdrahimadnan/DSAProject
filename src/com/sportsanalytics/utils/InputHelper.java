package com.sportsanalytics.utils;

import java.util.Scanner;

/**
 * Utility to safely read input from the console with parsing and validations.
 */
public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        while (line.isEmpty()) {
            System.out.println("Error: Input cannot be empty.");
            System.out.print(prompt);
            line = scanner.nextLine().trim();
        }
        return line;
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            int val = readInt(prompt);
            if (val >= min && val <= max) {
                return val;
            }
            System.out.printf("Error: Value must be between %d and %d.\n", min, max);
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid decimal number.");
            }
        }
    }

    public static double readDouble(String prompt, double min, double max) {
        while (true) {
            double val = readDouble(prompt);
            if (val >= min && val <= max) {
                return val;
            }
            System.out.printf("Error: Value must be between %.2f and %.2f.\n", min, max);
        }
    }

    /**
     * Reads a space-separated or comma-separated list of integers from the console.
     */
    public static int[] readIntArray(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return new int[0];
            }
            // Split by space, comma, or semi-colon
            String[] tokens = line.split("[,;\\s]+");
            int[] arr = new int[tokens.length];
            try {
                for (int i = 0; i < tokens.length; i++) {
                    arr[i] = Integer.parseInt(tokens[i].trim());
                }
                return arr;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid list of space-separated integers.");
            }
        }
    }
}
