package com.arrays;

public class TestArrDemo1 {

	public static void main(String[] args) {

		// Array Declaration
		int[] numbers;

		// Creation
		numbers = new int[10];// index : 0 to 9

		// Initialization
		numbers[0] = 101;
		numbers[1] = 102;
		numbers[2] = 103;
		numbers[3] = 104;
		numbers[4] = 105;

		// Representation
//		System.out.println(numbers[0]);
//		System.out.println(numbers[1]);
//		System.out.println(numbers[2]);
//		System.out.println(numbers[3]);
//		System.out.println(numbers[4]);

//		for (int i = 0; i < numbers.length; i++) {
//			System.out.println(numbers[i]);
//		}

		for (int a : numbers) {
			System.out.println(a);
		}

	}
}
