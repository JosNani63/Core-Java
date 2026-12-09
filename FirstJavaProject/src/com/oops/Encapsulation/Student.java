package com.oops.Encapsulation;

public class Student {

	private int studentId;
	private String studentName;
	private double studentFee;

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentFee(double studentFee) {
		this.studentFee = studentFee;
	}

	public double getStudentFee() {
		return studentFee;
	}
}