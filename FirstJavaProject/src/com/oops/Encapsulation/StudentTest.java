package com.oops.Encapsulation;

public class StudentTest {

	public static void main(String[] args) {

		Student s = new Student();

		s.setStudentId(101);
		s.setStudentName("Nani");
		s.setStudentFee(50000.00);

		System.out.println("Student ID : " + s.getStudentId());
		System.out.println("Student Name : " + s.getStudentName());
		System.out.println("Student Fee : " + s.getStudentFee());

	}
}