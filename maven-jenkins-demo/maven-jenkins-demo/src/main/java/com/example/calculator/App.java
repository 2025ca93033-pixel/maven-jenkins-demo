package com.example.calculator;

/**
 * Simple command-line calculator application.
 * Demonstrates a Maven project structure suitable for a Jenkins CI pipeline.
 */
public class App {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java -jar calculator.jar <num1> <operator> <num2>");
            System.out.println("Example: java -jar calculator.jar 5 + 3");
            return;
        }

        double num1 = Double.parseDouble(args[0]);
        String operator = args[1];
        double num2 = Double.parseDouble(args[2]);

        Calculator calculator = new Calculator();
        double result;

        switch (operator) {
            case "+":
                result = calculator.add(num1, num2);
                break;
            case "-":
                result = calculator.subtract(num1, num2);
                break;
            case "*":
                result = calculator.multiply(num1, num2);
                break;
            case "/":
                result = calculator.divide(num1, num2);
                break;
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }

        System.out.println("Result: " + result);
    }
}
