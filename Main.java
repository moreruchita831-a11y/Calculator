
package com.chatura.calculator;

import java.util.Scanner;


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("=== JAVA CALCULATOR ===");

        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        String operator = scanner.next();

        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        try {
            double result;

            switch (operator) {
                case "+":
                    result = calculator.add(a, b);
                    break;

                case "-":
                    result = calculator.subtract(a, b);
                    break;

                case "*":
                    result = calculator.multiply(a, b);
                    break;

                case "/":
                    result = calculator.divide(a, b);
                    break;

                default:
                    System.out.println("Invalid operator!");
                    scanner.close();
                    return;
            }

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
