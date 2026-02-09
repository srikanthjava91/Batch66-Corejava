package com.exceptionhandling;

import java.util.Scanner;

public class TestExDemo18 {

	void hello(String str) throws YashwanthException {
		try {
			System.out.println("in try !!!!");
			if (!str.isBlank()) {
				System.out.println("String is available ");
			} else {
				throw new YashwanthException("Something went wrong !");
			}
		} catch (YashwanthException e) {
			System.err.println("in catch !!!!");
		}finally{
			System.out.println("in finally");
			throw new YashwanthException("Something went wrong from finally!");
		}

	}

	void main(String[] args) throws YashwanthException {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");

		hello(" ");

		int age = sc.nextInt();

		if (age > 18) {
			System.out.println("you are eligible for Vote or Drive or marriage !");
		} else {
			throw new YashwanthException("Babu niku inka time undi ra !!");
		}

		System.out.println("main method started ");

	}

}
