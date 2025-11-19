package main;

import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Add add = new Add();
        Subtract sub = new Subtract();
        Multiply mul = new Multiply();
        Divide div = new Divide();
        Modulus mod = new Modulus();
        Percentage per = new Percentage();
        SquareRoot sqrt = new SquareRoot();

        System.out.println("=== Simple Calculator ===");

        System.out.print("Enter first number: ");
        double n1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double n2 = sc.nextDouble();

        System.out.println("Choose operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Modulus");
        System.out.println("6. Percentage (n1 / n2 * 100)");
        System.out.println("7. Square Root");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Result = " + add.add(n1, n2));
                break;

            case 2:
                System.out.println("Result = " + sub.subtract(n1, n2));
                break;

            case 3:
                System.out.println("Result = " + mul.multiply(n1, n2));
                break;

            case 4:
                try {
                    System.out.println("Result = " + div.divide(n1, n2));
                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 5:
              
                break;

            case 6:
             
                break;

            case 7:
               
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
