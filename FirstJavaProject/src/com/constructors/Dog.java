package com.constructors;
class Animal{
	int age=5;
	String breed="German Shephard";
	
	public static void main(String[]args) {
		System.out.println("Main method Started");
	}
}


public class Dog extends Animal {
	int age=6;
	String breed="German Shephard";
	public static void main(String[]args) {
		System.out.println("Main method Started");
		
		Dog d = new Dog();
		d.info();
	}
	void info() {
		System.out.println("The Dog age is : "+super.age);
		System.out.println("The Breed age is : "+super.breed);
		
		System.out.println("************* Dog ******************");
		
		System.out.println("The Dog age is : "+this.age);
		System.out.println("The Breed age is : "+this.breed);
	}
}
