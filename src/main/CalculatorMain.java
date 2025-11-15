package main;

import java.util.Scanner;

public class CalculatorMain {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Multiply mul = new Multiply();
	        Divide div = new Divide();

	        System.out.println("=== Simple Calculator ===");
	        System.out.print("Enter first number: ");
	        double n1 = sc.nextDouble();

	        System.out.print("Enter second number: ");
	        double n2 = sc.nextDouble();

	        System.out.println("Choose operation:");
	        System.out.println("1. Multiply");
	        System.out.println("2. Divide");
	        System.out.print("Enter your choice: ");

	        int choice = sc.nextInt();

	        switch (choice) {
	            case 1:
	                System.out.println("Result = " + mul.multiply(n1, n2));
	                break;

	            case 2:
	                try {
	                    System.out.println("Result = " + div.divide(n1, n2));
	                } catch (ArithmeticException e) {
	                    System.out.println("Error: " + e.getMessage());
	                }
	                break;

	            default:
	                System.out.println("Invalid choice!");
	        }

	        sc.close();
	    }

}
