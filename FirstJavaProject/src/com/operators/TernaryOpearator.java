package com.operators;

public class TernaryOpearator {

	public static void main(String[] args) {

		int a = 10;
		int b = 100;

		int max = (a>b)?a:b;
		System.out.println("Max value of two numbers is "+max);
		
		int age = 21;
		String isEligible = (age>18)?"Yes":"No";
		System.out.println("is the given age is eligible for Driving..? "+isEligible);
		
		int x = 10;
		int y = 20;
		int z = 30;
		
		int max1 = (x>y)?((x>z)?x:z):(y>z)?y:z;
		System.out.println("The MAx Value is : "+max1);
		
		
	}

}
