package com.operators;

public class ComparisionOperator {

	public static void main(String[] args) {
	int a =10;
	int b = 20;
	int c = 20;
	
	System.out.println(a==b);//false
	System.out.println(c==b);//true
	System.out.println(a<b);//true
	System.out.println(b <= c);//false
	System.out.println(c >= a);

	
	
	String s ="Nani";
	String s1 = new String("Nani");
	String s2 = new String("Satya");
	
	System.out.println(s == s1);//false
	System.out.println(s.equals(s1));
	
	
	}
}
