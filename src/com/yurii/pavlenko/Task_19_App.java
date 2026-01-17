package com.yurii.pavlenko;

/**
 * Task 19: Calculating total game score from string inputs.
 * Demonstrates parsing negative numeric strings and performing addition.
 */
public class Task_19_App {
    public static void main(String[] args) {
        // 1. Create String variables with negative numeric values
        String point1Str = "-10";
        String point2Str = "-25";

        // 2. Parse strings into integers (Clean Code approach)
        int point1 = Integer.parseInt(point1Str);
        int point2 = Integer.parseInt(point2Str);

        // 3. Perform addition to get the total score
        int totalScore = point1 + point2;

        // 4. Output the result to the screen
        System.out.println("Total Game Score: " + totalScore);
    }
}