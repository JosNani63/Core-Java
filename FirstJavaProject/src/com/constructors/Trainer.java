package com.constructors;


class Person{
	int age;
	String name;
	String city;
	
	
public Person() {
	System.out.println("Person class constructor called");
}

public Person(int age,String name,String city) {
	super();
	this.age=age;
	this.name=name;
	this.city=city;
}
}
public class Trainer extends Person {

	Trainer(){
		super(26,"unkown","KKD");
		System.out.println("no arg constructor called ");
		
	}
	Trainer(int age,String name,String city){
		this.age=age;
		this.name=name;
		this.city=city;
		
	}
	public static void main(String[] args) {
		System.out.println("Trainer class constructor called");
Trainer t = new Trainer();
t.info();
Trainer t1 = new Trainer(21,"Santosh","AMP");
t1.info();
	}
void info() {
	System.out.println("Age of the Trainer : "+age);
	System.out.println("Name of the Trainer : "+name);
	System.out.println("City of the Trainer : "+city);
}
}
