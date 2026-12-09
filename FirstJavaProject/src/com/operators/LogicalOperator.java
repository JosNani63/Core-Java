package com.operators;

public class LogicalOperator {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		int x = 10;
		int y = 20;
		int z = 30;
		
		System.out.println(true && true);//true
		System.out.println(true && false);//false
		System.out.println(false && true);//false
		
		System.out.println(++x <= 10 && ++x >= 10);
		System.out.println("x value : "+x);//11
		
		System.out.println(x>y && x>z);//false
		System.out.println(x<y && x<z);//true
		
		System.out.println("********************* Logical || OR ");
		 
		
	}
}
