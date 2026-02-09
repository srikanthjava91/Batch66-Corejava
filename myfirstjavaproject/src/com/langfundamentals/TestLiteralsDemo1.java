package com.langfundamentals;

public class TestLiteralsDemo1 {

	public static void main(String[] args) {

		// Decimal Literals : Base10, Range is 0 to 9
		int a = 123;
		int a1 = 456;
		int a2 = 1230;

		// In Java, Any number starts with 0 will consider as Octal Literals
		// Octal Literals : base is 8, Range is : 0 to 7
		int a3 = 0123;
//		1*8^2 +2*8^1 +3*8^0  --> 64 + 16 + 3 = 83 
		int a4 = 0456;
//		4*8^2 +5*8^1 +6*8^0 --> 302
		int a5 = 0675;// 445
//		int a6 = 0876;//CE //The literal 0876 of type int is out of range 

//		In Java, Any number starts with 0x or 0X will consider as Hexa-Decimal Literals.
//		Hexa Decimal Literals : base is 16, Range is 0 to 9 and A-F/a-f
//		a/A =10 b/B =11 c/C = 12 d/D =13 e/E = 14 f/F =15
//		

		int a6 = 0x123;
		// 1*16^2 +2*16^1 +3*16^0
		// 256 + 32 + 3 = 291 

		int a7 = 0xabc;
		//10*16^2 +11*16^1 +12*16^0  = 2560 + 176 + 12 = 2748
		
		int a8 = 0Xbee;
		int a9 = 0X12ab;
		int a10 = 0XDAD;
		

		System.out.println(a);// 123
		System.out.println(a1);// 456
		System.out.println(a2);// 1230

		System.out.println(a3);// 83
		System.out.println(a4);// 302

		System.out.println(a5);
		System.out.println(a6);
		System.out.println(a7);

	}
}
