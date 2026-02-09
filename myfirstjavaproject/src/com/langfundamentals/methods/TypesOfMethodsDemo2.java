package com.langfundamentals.methods;

//In Java, We have Arithmetic Operators + - * / % 
//WAP to calculate addition subtraction multiplication division and modulus
//1) No return type +  no arguments.
public class TypesOfMethodsDemo2 {

	public static void main(String[] args) {

		System.out.println("main method started !");
		TypesOfMethodsDemo2 t2 = new TypesOfMethodsDemo2();
		t2.substraction();

		int s = t2.additionOfTwoNumber();
		System.out.println("sum of two numbers : " + s);
		System.out.println(s * 10);

		t2.multiplication();
		t2.division();
		t2.modulus();

		System.out.println("main method ended !");

	}

	void division() {
		System.out.println("In division ******** quotient ");
		int a = 10;
		int b = 2;
		System.out.println(a / b);// 5
	}

	//// 1) No return type + no arguments.
	void substraction() {
		System.out.println("in subtraction ***** Difference");
		int a = 10;
		int b = 20;
		System.out.println(b - a);
	}

	void modulus() {
		System.out.println("in modulus ********** reminder ");
		int m = 98;
		int n = 6;

		System.out.println(m % n);// 98%6 --> 6)98(16
//											    96
//											-------
//											   2

	}

	void multiplication() {
		System.out.println("in multiplication *********** Product");
		int x = 10;
		int y = 65;
		System.out.println(x * y);
	}

	// 1) with return type + no arguments.
	int additionOfTwoNumber() {
		System.out.println("in addition ****** sum");
		int sum = 0;
		int a = 9;
		int b = 8;
		sum = a + b;
		return sum;

	}

}
