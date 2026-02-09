package com.langfundamentals;

//Primitive Data Types 
//byte short int long float double 
//int --> char --> int 
public class TestDataTypesDemo1 {
	// If we give more than 127, we will get below CE.
	// Type mismatch: cannot convert from int to byte
	// byte range = -128 to 127
	// -128 -127 -126 -125 ....... 0 1 2 3 4 5 6 ..... 125 126 127
	byte b = 127;
	byte b1 = (byte) 257;// explicit type casting

	// short 2 bytes = 16 bits = 2^15
	// short range = -32768 to 32767
	// Type mismatch: cannot convert from int to short
	short s = -32767;
	short s1 = (short) -32768;//// explicit type casting

	// int 4 bytes = 32 bits = 2^31
	// int range : -2147483648 to 2147483647
	// The literal 2147483648 of type int is out of range
	int i1 = 8764653;
	int i = (int) 2147483649L;

	// long 8 bytes = 64 bits = 2^63
	// long range = 9223372036854775807
	// The literal 9223372036854775808L of type long is out of range
	long l = 9223372036854775807L;
	long l2 = 9972677655l;

	// float 4 bytes = 32 bits 3.14E78
	// Without pre-fix we will get below CE.
	// Type mismatch: cannot convert from double to float
	float f = 5.9F;
	float f1 = 765.5645676875654F;

	// long 8 bytes = 64 bits = 1.7E708
	double d = 5.9;
	double d1 = 765.5645676875654D;

	// char 2 bytes = 32767 + 32768
	// char range 0 to 65535
	char c = 'M';// single character in single quotes
	char c1 = 97;// --> a ASCII code
	// int to char is happening automatically is the concept of Implicit Type
	// Casting
	char c2 = 543;// A
	char c3 = '\u0021';// unicode values

	int i3 = 'A';// char is converting int is the concept of Implicit Type-casting

	boolean boo = true;

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestDataTypesDemo1 t1 = new TestDataTypesDemo1();
		System.out.println("byte value :" + t1.b);// 0
		System.out.println("byte value :" + t1.b1);// 0

		System.out.println("short value: " + t1.s);// 0
		System.out.println("short value: " + t1.s1);// 0

		System.out.println("int value : " + t1.i);// 0
		System.out.println("int3 value : " + t1.i3);// 0

		System.out.println("long value : " + t1.l);// 0
		System.out.println("long value : " + t1.l2);// 0

		System.out.println("float value: " + t1.f);// 0.0
		System.out.println("float value: " + t1.f1);// 0.0

		System.out.println("double value : " + t1.d);// 0.0
		System.out.println("double value : " + t1.d1);// 0.0

		System.out.println("char vaue : " + t1.c);//
		System.out.println("char vaue : " + t1.c1);//
		System.out.println("char vaue : " + t1.c2);//
		System.out.println("char vaue : " + t1.c3);//

		System.out.println("boolean value: " + t1.boo);// false

	}

}
