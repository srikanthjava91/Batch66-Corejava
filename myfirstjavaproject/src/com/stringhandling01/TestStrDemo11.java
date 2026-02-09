package com.stringhandling01;

import java.util.Scanner;

public class TestStrDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your username : ");
		String uname = sc.next();

		System.out.println("Enter your password : ");
		String password = sc.next();

		if (uname.equalsIgnoreCase("Admin") && password.equals("Admin@12345")) {
			System.out.println("Welcome : " + uname);
		} else {
			System.err.println("Invalid user credentials !");
		}

	}
}
