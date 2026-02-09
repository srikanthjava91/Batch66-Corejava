package com.arrays;

public class TestArraysDemo2 {

	public static void main(String[] args) {

		// Variable must provide either dimension expressions or an array initializer
//		String[] names = new String[];

//		 The literal 2147483648 of type int is out of range
//		Max int value we can keep for array size.
//		java.lang.OutOfMemoryError: 
//		String[] names1 = new String[2147483647];// 0 1 2 3 4

//		java.lang.NegativeArraySizeException: -5
//		String[] names = new String[-5];

		System.out.println("main method strated !");
		String[] names = new String[10];// 0 1 2 3 4
		names[0] = "Smirti";
		names[1] = "Richa";
		names[2] = "Deepthi";
		names[3] = "Sricharni";
		names[4] = "Harman Preet";
		
//		java.lang.ArrayIndexOutOfBoundsException: 
//		Index 5 out of bounds for length 5
//		names[5] = "Shafali";
		

		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i] + " ");
		}

	}

}
