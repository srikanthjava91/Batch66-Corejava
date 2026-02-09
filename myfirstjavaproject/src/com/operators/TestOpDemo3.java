package com.operators;

//Unary Operators 
//+ - ++ -- 
//++ Increment Operators 
//	--> a++ --> Post Increment 
//  --> ++a --> Pre Increment 
//-- Decrement Operators 
//	--> a--  --> Post Decrement 
//  --> --a --> pre decrement 
public class TestOpDemo3 {

	public static void main(String[] args) {

		int a = 5;
		int b = 6;
		System.out.println(+a);// 5
//		System.out.println(-a);

		System.out.println(++a);// 6 // a = a+1
		System.out.println(++a);// 7
		System.out.println(a++);// 7 --> 8
		System.out.println(a++);// 8 --> 9
//
		System.out.println(--b);// 5
		System.out.println(b--);// 5 --> 4
		System.out.println(b++);// 4 --> 5
		System.out.println(--b);// 4
		System.out.println(b--);// 4 --> 3
		System.out.println(++b);// 4

		System.out.println("A value : " + a);// 9
		System.out.println("B value : " + b);// 4

	}

}
