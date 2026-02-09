package com.operators;

public class TestOpDemo7 {

	public static void main(String[] args) {

		System.out.println("*************&");
		System.out.println(10 & 5);// 0
		System.out.println(116 & 28);// 20
		System.out.println(67 & 36);// 0
		System.out.println(112 & 76);// 64
		System.out.println(98 & 54);// 34

		System.out.println("*************|");
		System.out.println(10 | 5);// 15
		System.out.println(116 | 28);// 124
		System.out.println(67 | 36);// 103
		System.out.println(112 | 76);// 124
		System.out.println(98 | 54);// 118

		System.out.println("*************^");
		System.out.println(10 ^ 5);// 15
		System.out.println(116 ^ 28);// 104
		System.out.println(67 ^ 36);// 103
		System.out.println(112 ^ 76);// 60
		System.out.println(98 ^ 54);// 84

		System.out.println("************~");
		System.out.println(~100);// -(n+1)

	}

}
