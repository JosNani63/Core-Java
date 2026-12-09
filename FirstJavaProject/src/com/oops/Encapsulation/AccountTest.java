package com.oops.Encapsulation;

public class AccountTest {

	public static void main(String[] args) {

		Account a = new Account();

		a.setAccountNumber(35623858);
		a.setBalance(100000.00);
		a.setName("Nani");

		System.out.println("Account NUmber : " + a.getAccountNumber());
		System.out.println("Balance : " + a.getBalance());
		System.out.println("Customer Name : " + a.getName());
	}
}
