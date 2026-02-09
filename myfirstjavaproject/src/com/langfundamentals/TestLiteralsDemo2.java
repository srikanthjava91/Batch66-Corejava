package com.langfundamentals;

//By default RHS any decimal or floating point data will consider as double.
//
public class TestLiteralsDemo2 {

	public static void main(String[] args) {
		float f1 = 100;
		float f2 = -374;
		float f3 = 10.5F;
//			float f4 = 10.5;//Type mismatch: cannot convert from double to float

		float f5 = 1230;
		float f6 = 0123;// Octal
		float f7 = 0123.5F;// Floating
		float f8 = 0x123;// Hexa-Decimal
//		float f9 = 0x123.5F;//Invalid hex literal number

		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f3);
//		System.out.println(f4);
		System.out.println(f5);
		System.out.println("f6 : " + f6);// 83.0
		System.out.println(f7);
		System.out.println(f8);
//		System.out.println(f9);

//			

	}

}
