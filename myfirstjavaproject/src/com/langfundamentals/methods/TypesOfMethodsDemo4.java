package com.langfundamentals.methods;

import java.util.Scanner;

//No return type + with arguments. 
public class TypesOfMethodsDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		TypesOfMethodsDemo4 t = new TypesOfMethodsDemo4();

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your Roll number : ");
		int rno = sc.nextInt();

		System.out.println("Enter your first name : ");
		sc.nextLine();
		String fname = sc.nextLine();

		System.out.println("Enter your last name : ");
		String lname = sc.nextLine();

		System.out.println("Enter your height :");
		float height = sc.nextFloat();

		System.out.println("Enter your weight : ");
		double weight = sc.nextDouble();

		System.out.println("Enter your Gender info : ");
		char gen = sc.next().charAt(0); // method chaining

		// calling the method by passing int value
		t.getFullRollNumber(rno);
		t.getFullName(fname, lname);
		t.getHeightAndWeight(height, weight);
		t.getGenderInfo(gen);

		sc.close();

	}

	void getGenderInfo(char c) {
		System.out.println("Gender info : " + c);
	}

	void getHeightAndWeight(float h, double w) {
		System.out.println("Height of Student is : " + h);
		System.out.println("Weight of the Student is : " + w);
	}

	void getFullName(String fname, String lname) {
		System.out.println("Full Name of the Student is : " + lname + " " + fname);
	}

	void getFullRollNumber(int rollno) {
		System.out.println("Displaying Original Roll Number: ");
		System.out.println("JFS-B66-" + rollno);
	}

}
