package com.wipro.bank;

import java.util.Scanner;

/**
 * A Java program that demonstrates different methods to reverse a string
 */
public class StringReverser {

    /**
     * Method 1: Using StringBuilder (Most efficient)
     */
    public static String reverseUsingStringBuilder(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * Method 2: Using character array
     */
    public static String reverseUsingCharArray(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        char[] charArray = str.toCharArray();
        int left = 0;
        int right = charArray.length - 1;
        
        while (left < right) {
            // Swap characters
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            
            left++;
            right--;
        }
        
        return new String(charArray);
    }

    /**
     * Method 3: Using recursion
     */
    public static String reverseUsingRecursion(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        return reverseUsingRecursion(str.substring(1)) + str.charAt(0);
    }

    /**
     * Method 4: Using a loop with string concatenation (Less efficient)
     */
    public static String reverseUsingLoop(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    /**
     * Method 5: Using streams (Java 8+)
     */
    public static String reverseUsingStreams(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(StringBuilder::new, (sb, c) -> sb.insert(0, c), StringBuilder::append)
                .toString();
    }

    /**
     * Utility method to demonstrate all reverse methods
     */
    public static void demonstrateAllMethods(String input) {
        System.out.println("Original String: " + input);
        System.out.println("Method 1 (StringBuilder): " + reverseUsingStringBuilder(input));
        System.out.println("Method 2 (Character Array): " + reverseUsingCharArray(input));
        System.out.println("Method 3 (Recursion): " + reverseUsingRecursion(input));
        System.out.println("Method 4 (Loop): " + reverseUsingLoop(input));
        System.out.println("Method 5 (Streams): " + reverseUsingStreams(input));
        System.out.println("=" * 50);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== String Reverser Program ===");
        System.out.println("This program demonstrates 5 different methods to reverse a string.");
        
        while (true) {
            System.out.print("\nEnter a string to reverse (or 'quit' to exit): ");
            String input = scanner.nextLine();
            
            if ("quit".equalsIgnoreCase(input.trim())) {
                System.out.println("Thank you for using String Reverser!");
                break;
            }
            
            if (input.trim().isEmpty()) {
                System.out.println("Please enter a valid string.");
                continue;
            }
            
            System.out.println("\n" + "=".repeat(50));
            demonstrateAllMethods(input);
            
            // Performance comparison for longer strings
            if (input.length() > 10) {
                System.out.println("\nPerformance Test (1000 iterations):");
                performanceTest(input);
            }
        }
        
        scanner.close();
    }
    
    /**
     * Simple performance test to compare methods
     */
    private static void performanceTest(String input) {
        int iterations = 1000;
        
        // Test StringBuilder method
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            reverseUsingStringBuilder(input);
        }
        long sbTime = System.nanoTime() - startTime;
        
        // Test Character Array method
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            reverseUsingCharArray(input);
        }
        long arrayTime = System.nanoTime() - startTime;
        
        // Test Loop method
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            reverseUsingLoop(input);
        }
        long loopTime = System.nanoTime() - startTime;
        
        System.out.println("StringBuilder: " + (sbTime / 1000000.0) + " ms");
        System.out.println("Character Array: " + (arrayTime / 1000000.0) + " ms");
        System.out.println("String Loop: " + (loopTime / 1000000.0) + " ms");
    }
}
