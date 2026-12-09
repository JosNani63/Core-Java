package com.constructors;

class Sport{
	int teamSize;
	String rules;
	String timeInseconds;
	
	public Sport(int teamSize,String rules,String timeInseconds){
		System.out.println("main method started");
		this.teamSize=teamSize;
		this.rules=rules;
		this.timeInseconds=timeInseconds;
	}
	public static void main(String[]args) {
		System.out.println("main methos started");
	}
	
}

public class football {
 
	public football() {
		System.out.println("Football no arg constructor called");
	}
	public static void main(String[] args) {
		System.out.println("main methos started");
football f = new football();
	}

}
