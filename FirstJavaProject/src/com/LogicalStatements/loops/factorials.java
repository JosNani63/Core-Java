package com.LogicalStatements.loops;

import java.util.Scanner;

public class factorials {

	public static void main(String[] args) {

		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();

		 int fact = Factorial(n);
		System.out.println("Factorial of a given number is : " + fact);
	}

	static int Factorial(int n) {
		int fact = 1;
		for (int i = n; i >= 1; i--) {
			fact = fact * i;
		}
		return fact;

	}
}
