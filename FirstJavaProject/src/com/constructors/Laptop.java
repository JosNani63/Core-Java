package com.constructors;

class Product {
	String model;
	String brand;
	String color;
	double price;
	
	public Product() {
		System.out.println("No-arg Constructor Called");
	}
	

	public static void main(String[] args) {
		System.out.println("Main method Started from Product !!");
	}
}

public class Laptop extends Product {
	
	public Laptop() {
		System.out.println("No-arg Constructor Called");
	}

	public static void main(String[] args) {
		System.out.println("Main method Started from Laptop !!");
		Laptop l = new Laptop();
		l.laptopInfo();
	}

	void laptopInfo() {
		System.out.println("model of the laptop is : " + model);
		System.out.println("brand of the laptop is : " + brand);
		System.out.println("color of the laptop is : " + color);
		System.out.println("price of the laptop is : " + price);
	}

}
