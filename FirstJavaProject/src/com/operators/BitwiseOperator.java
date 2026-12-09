package com.operators;

public class BitwiseOperator {

	public static void main(String[] args) {
		System.out.println(false & true);//false
		System.out.println(85 & 5);
		System.out.println(116 & 23);//20
		System.out.println(79 & 45);//13
		System.out.println(87 & 34);//2
		System.out.println(67 & 26);//2
		
		System.out.println(85 | 5);
		System.out.println(116 | 23);//119
		System.out.println(79 | 45);//111
		System.out.println(87 | 34);//119
		System.out.println(67 | 26);//91
		
		System.out.println(true ^  true);
		System.out.println(true ^ false);//20
		System.out.println(false ^ true );//13
		System.out.println(false ^ false);//2
		
		System.out.println(85 ^ 5);
		System.out.println(116 ^ 23);//99
		System.out.println(79 ^ 45);//98
		System.out.println(87 ^ 34);//117
		System.out.println(67 ^ 26);//89
		
		
		
		
 

	}

}
