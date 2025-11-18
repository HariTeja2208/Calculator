package main;

public class SquareRoot {

    public static void main(String[] args) {
     
        double number1 = 25.0;
        double result1 = Math.sqrt(number1);
        System.out.println("The square root of " + number1 + " is: " + result1); // Output: 5.0

        double number2 = 10.0;
        double result2 = Math.sqrt(number2);
        System.out.println("The square root of " + number2 + " is: " + result2); // Output: 3.1622776601683795

        // Math.sqrt() returns NaN (Not a Number) for negative inputs
        double number3 = -9.0;
        double result3 = Math.sqrt(number3);
        System.out.println("The square root of " + number3 + " is: " + result3); // Output: NaN

        // --- Demonstration of Custom Safe Calculation Method ---
        System.out.println("\n--- Using safeSquareRoot Method ---");

        System.out.println("Safe square root of 49.0: " + safeSquareRoot(49.0));
        System.out.println("Safe square root of 2.0: " + safeSquareRoot(2.0));
        System.out.println("Safe square root of -4.0: " + safeSquareRoot(-4.0));
    }


    public static double safeSquareRoot(double number) {
        if (number < 0) {
            System.err.println("Error: Cannot calculate the real square root of a negative number: " + number);
           
            return -1.0;
        }
        return Math.sqrt(number);
    }

}


















