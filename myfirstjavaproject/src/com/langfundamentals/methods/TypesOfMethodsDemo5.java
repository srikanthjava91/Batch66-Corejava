package com.langfundamentals.methods;

import java.util.Scanner;

public class TypesOfMethodsDemo5 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started ");
		TypesOfMethodsDemo5 t1 = new TypesOfMethodsDemo5();
		double bonus = t1.getEmployeeBonusInfo();
		double salary = t1.getEmployeeSalary();

		System.out.println("Total salary of the Employee : " + (salary + bonus));
	}

	double getEmployeeBonusInfo() {
		double bonus = 0.0;
		System.out.println("Enter your Bonus : ");
		bonus = sc.nextDouble();
		return bonus;
	}

	double getEmployeeSalary() {
		double sal = 0.0;
		System.out.println("Enter your salary : ");
		sal = sc.nextDouble();
		return sal;
	}

}
