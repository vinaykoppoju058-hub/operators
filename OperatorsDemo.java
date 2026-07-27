package com.operators;

public class OperatorsDemo {

	public static void main(String[] args) {
		 int a = 20;
	        int b = 10;

	        // Arithmetic Operators
	        System.out.println("Addition: " + (a + b));
	        System.out.println("Subtraction: " + (a - b));
	        System.out.println("Multiplication: " + (a * b));
	        System.out.println("Division: " + (a / b));
	        System.out.println("Modulus: " + (a % b));

	        // Relational Operators
	        System.out.println("a > b : " + (a > b));
	        System.out.println("a == b : " + (a == b));

	        // Logical Operators
	        System.out.println("(a > b && b > 0): " + (a > b && b > 0));
	        System.out.println("(a < b || b > 0): " + (a < b || b > 0));

	        // Unary Operators
	        a++;
	        b--;
	        System.out.println("a after increment: " + a);
	        System.out.println("b after decrement: " + b);

	        // Assignment Operator
	        int c = 5;
	        c += 10;
	        System.out.println("c = " + c);
	}

}
