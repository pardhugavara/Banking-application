package com.wipro.bank;

import java.util.Scanner;

/**
 * A Java program to calculate the product of digits of a given number
 * Example: For number 1234, the product is 1 × 2 × 3 × 4 = 24
 */
public class DigitProductCalculator {

    /**
     * Method 1: Calculate product using while loop and modulo operation
     */
    public static long calculateProductUsingLoop(long number) {
        // Handle negative numbers by taking absolute value
        number = Math.abs(number);
        
        // Handle special case of 0
        if (number == 0) {
            return 0;
        }
        
        long product = 1;
        while (number > 0) {
            int digit = (int) (number % 10);
            product *= digit;
            number /= 10;
        }
        
        return product;
    }

    /**
     * Method 2: Calculate product using string conversion
     */
    public static long calculateProductUsingString(long number) {
        // Handle negative numbers by taking absolute value
        String numStr = String.valueOf(Math.abs(number));
        
        long product = 1;
        for (char digitChar : numStr.toCharArray()) {
            int digit = Character.getNumericValue(digitChar);
            product *= digit;
        }
        
        return product;
    }

    /**
     * Method 3: Calculate product using recursion
     */
    public static long calculateProductUsingRecursion(long number) {
        // Handle negative numbers by taking absolute value
        number = Math.abs(number);
        
        // Base case
        if (number < 10) {
            return number;
        }
        
        // Recursive case: multiply last digit with product of remaining digits
        return (number % 10) * calculateProductUsingRecursion(number / 10);
    }

    /**
     * Method 4: Calculate product with detailed step-by-step output
     */
    public static long calculateProductWithSteps(long number) {
        long originalNumber = number;
        number = Math.abs(number);
        
        if (number == 0) {
            System.out.println("Number: " + originalNumber);
            System.out.println("Product of digits: 0");
            return 0;
        }
        
        System.out.println("Number: " + originalNumber);
        System.out.print("Calculation: ");
        
        long product = 1;
        String calculation = "";
        long temp = number;
        
        // Build the calculation string
        while (temp > 0) {
            int digit = (int) (temp % 10);
            if (!calculation.isEmpty()) {
                calculation = digit + " × " + calculation;
            } else {
                calculation = String.valueOf(digit);
            }
            product *= digit;
            temp /= 10;
        }
        
        System.out.println(calculation + " = " + product);
        return product;
    }

    /**
     * Method to handle multiple numbers and show all calculation methods
     */
    public static void demonstrateAllMethods(long number) {
        System.out.println("=".repeat(60));
        System.out.println("Number: " + number);
        System.out.println("Method 1 (Loop): " + calculateProductUsingLoop(number));
        System.out.println("Method 2 (String): " + calculateProductUsingString(number));
        System.out.println("Method 3 (Recursion): " + calculateProductUsingRecursion(number));
        System.out.println();
        System.out.println("Detailed calculation:");
        calculateProductWithSteps(number);
        System.out.println("=".repeat(60));
    }

    /**
     * Method to find numbers with specific product of digits
     */
    public static void findNumbersWithProduct(int targetProduct, int startRange, int endRange) {
        System.out.println("\nNumbers between " + startRange + " and " + endRange + 
                          " whose digits have product " + targetProduct + ":");
        
        boolean found = false;
        for (int i = startRange; i <= endRange; i++) {
            if (calculateProductUsingLoop(i) == targetProduct) {
                System.out.print(i + " ");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No numbers found in the given range.");
        } else {
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Digit Product Calculator ===");
        System.out.println("This program calculates the product of digits of a number.");
        System.out.println("Example: For 1234, the product is 1 × 2 × 3 × 4 = 24");
        
        // Demo with example numbers
        System.out.println("\n--- Demo Examples ---");
        long[] examples = {1234, 567, 0, 999, 12345, -789};
        
        for (long example : examples) {
            demonstrateAllMethods(example);
        }
        
        // Interactive mode
        while (true) {
            System.out.println("\n--- Interactive Mode ---");
            System.out.println("Choose an option:");
            System.out.println("1. Calculate product of digits for a number");
            System.out.println("2. Find numbers with specific digit product");
            System.out.println("3. Performance test");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    long number = scanner.nextLong();
                    demonstrateAllMethods(number);
                    break;
                    
                case 2:
                    System.out.print("Enter target product: ");
                    int targetProduct = scanner.nextInt();
                    System.out.print("Enter start range: ");
                    int startRange = scanner.nextInt();
                    System.out.print("Enter end range: ");
                    int endRange = scanner.nextInt();
                    findNumbersWithProduct(targetProduct, startRange, endRange);
                    break;
                    
                case 3:
                    performanceTest();
                    break;
                    
                case 4:
                    System.out.println("Thank you for using Digit Product Calculator!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Performance test to compare different methods
     */
    private static void performanceTest() {
        System.out.println("\n--- Performance Test ---");
        long testNumber = 123456789L;
        int iterations = 100000;
        
        // Test Method 1 (Loop)
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            calculateProductUsingLoop(testNumber);
        }
        long loopTime = System.nanoTime() - startTime;
        
        // Test Method 2 (String)
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            calculateProductUsingString(testNumber);
        }
        long stringTime = System.nanoTime() - startTime;
        
        // Test Method 3 (Recursion)
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            calculateProductUsingRecursion(testNumber);
        }
        long recursionTime = System.nanoTime() - startTime;
        
        System.out.println("Performance results for " + iterations + " iterations with number " + testNumber + ":");
        System.out.println("Loop method: " + (loopTime / 1000000.0) + " ms");
        System.out.println("String method: " + (stringTime / 1000000.0) + " ms");
        System.out.println("Recursion method: " + (recursionTime / 1000000.0) + " ms");
        
        // Determine fastest method
        long fastest = Math.min(loopTime, Math.min(stringTime, recursionTime));
        if (fastest == loopTime) {
            System.out.println("Fastest: Loop method");
        } else if (fastest == stringTime) {
            System.out.println("Fastest: String method");
        } else {
            System.out.println("Fastest: Recursion method");
        }
    }
}
