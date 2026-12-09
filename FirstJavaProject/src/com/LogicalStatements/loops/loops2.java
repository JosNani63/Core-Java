package com.LogicalStatements.loops;

//Program to print 10 to 0 numbers..!
public class loops2 {

	public static void main(String[] args) {

		for (int i = 10; i >= 0; i--) {

			if (i % 2 == 0 && i != 0) {
				System.out.println(i);

			}
		}
	}

}
