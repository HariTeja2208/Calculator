package main;

public class Modulus {
	public double mod(double a, double b) {
	if (b == 0) {
        throw new ArithmeticException("Cannot divide by zero!");
    }
    return a % b;
}
}

