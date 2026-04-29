package web.service;

/**
 * Service class for handling math question calculations
 * Supports addition, subtraction and multiplication operations
 * Handles invalid input (empty, non-numeric, null) safely
 */
public class MathQuestionService {

    /**
     * Q1: Calculate addition of two numbers
     * @param number1 first number in String format
     * @param number2 second number in String format
     * @return calculation result (Double), null if input is invalid
     */
    public static Double q1Addition(String number1, String number2) {
        try {
            // Convert string inputs to double values
            double num1 = Double.parseDouble(number1.trim());
            double num2 = Double.parseDouble(number2.trim());
            return num1 + num2;
        } catch (Exception e) {
            // Return null for invalid/empty/null input
            return null;
        }
    }

    /**
     * Q2: Calculate subtraction of two numbers
     * @param number1 first number in String format
     * @param number2 second number in String format
     * @return calculation result (Double), null if input is invalid
     */
    public static Double q2Subtraction(String number1, String number2) {
        try {
            double num1 = Double.parseDouble(number1.trim());
            double num2 = Double.parseDouble(number2.trim());
            return num1 - num2;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Q3: Calculate multiplication of two numbers
     * @param number1 first number in String format
     * @param number2 second number in String format
     * @return calculation result (Double), null if input is invalid
     */
    public static Double q3Multiplication(String number1, String number2) {
        try {
            double num1 = Double.parseDouble(number1.trim());
            double num2 = Double.parseDouble(number2.trim());
            return num1 * num2;
        } catch (Exception e) {
            return null;
        }
    }
}