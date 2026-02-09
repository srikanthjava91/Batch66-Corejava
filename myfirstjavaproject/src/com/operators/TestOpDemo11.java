package com.operators;

//Integer extends Number extends Object 
public class TestOpDemo11 {

	public static void main(String[] args) {

		Integer i = 10;
		Number n1 = 100;

//		int x = 10.5;/Type mismatch: cannot convert from double to int
		int x = (int) 10.5;
		System.out.println(x);// 10

//		int i1 = 10;
//		System.out.println(i1 instanceof Integer);

		System.out.println(i instanceof Integer);// true
		System.out.println(i instanceof Number);// true
		System.out.println(i instanceof Object);// true
		System.out.println(n1 instanceof Number);// true
		System.out.println(n1 instanceof Integer);// true

		System.out.println("******************");
//		System.out.println(i instanceof Float);//Incompatible conditional operand types Integer and Float
		System.out.println(null instanceof Object);
		System.out.println(null instanceof Integer);

		String s = "Srikanth";
		System.out.println(s instanceof String);// true
		System.out.println(s instanceof Object);// true
//		System.out.println(s instanceof Number);//Incompatible conditional operand types String and Number

	}

}
