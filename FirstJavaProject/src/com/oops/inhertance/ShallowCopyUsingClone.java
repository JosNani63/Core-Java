package com.oops.inhertance;

class Employee implements Cloneable{
	int id;
	String name;
	Adress adress;
	public Employee(int id, String name, Adress adress) {
		super();
		this.id = id;
		this.name = name;
		this.adress = adress;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", adress=" + adress + "]";
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
}

class Adress{
	String city;

	public Adress(String city) {
		super();
		this.city = city;
	}

	@Override
	public String toString() {
		return "Adress [city=" + city + "]";
	}
}

public class ShallowCopyUsingClone {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Adress add = new Adress("Hyderabad");
		Employee emp1 = new Employee(1,"Nani", add);
		
		System.out.println("**********************************");
		
		System.out.println("Employee ID: " + emp1.id);
		System.out.println("Employee Name: " + emp1.name);
		System.out.println("Employee Address: " + emp1.adress.city);
		
		System.out.println("**********************************");

		Employee emp2 =  (Employee) emp1.clone();
		
		emp2.id = 1;
		emp2.name = "Santosh";
		emp2.adress.city = "Banglore";
		
		System.out.println("Employee ID: " + emp2.id);
		System.out.println("Employee Name: " + emp2.name);
		System.out.println("Employee Address: " + emp2.adress.city);
		
System.out.println("**********************************");
		
		System.out.println("Employee ID: " + emp1.id);
		System.out.println("Employee Name: " + emp1.name);
		System.out.println("Employee Address: " + emp1.adress.city);
	}

}
