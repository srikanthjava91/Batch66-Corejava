package com.arrays;

public class TestArrDemo16 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		int[][][] numbers = new int[3][2][2];// 0 1 2 --> 0 1 --> 0 1
		// 000 001
		// 010 011

//		System.out.println(numbers.length);// 3
//		System.out.println(numbers[0].length);//
//		System.out.println(numbers[0][0].length);//

		numbers[0][0][0] = 100;
		numbers[1][1][1] = 200;
		numbers[2][1][1] = 300;

		for (int[][] n2 : numbers) {
			for (int[] n1 : n2) {
				for (int n : n1) {
					System.out.print(n +" ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}
}
