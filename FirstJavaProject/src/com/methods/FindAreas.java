package com.methods;

import java.util.Scanner;

// This Program Is example for the with return type and with parameters
public class FindAreas {
	Scanner sc = new Scanner(System.in);

	void main(String[] args) {
		System.out.println("Main Method Started");

		System.out.println(" Enter the length : ");
		double l = sc.nextDouble();

		System.out.println(" Enter the breath : ");
		double b = sc.nextDouble();

		double AR = AreaOfRectangle(l, b);
		System.out.println("The area of Reactangle is : " + AR);

		System.out.println("Enter the radius : ");
		double r = sc.nextDouble();

		double AC = AreaOfCircle(r);
		System.out.println("The area of Cirlce is : " + AC);

	}

	double AreaOfRectangle(double l, double b) {
		double AreaR = l * b;
		return AreaR;
	}

	double AreaOfCircle(double r) {
		double AC = Math.PI * r * r;
		return AC;

	}
}
