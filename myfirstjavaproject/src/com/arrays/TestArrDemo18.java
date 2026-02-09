package com.arrays;

public class TestArrDemo18 {

	public static void main(String[] args) {
//		int[][][] arr = new int[3][2][3];// 0 1 2 ---> 0 1 --> 0 1

		int[][][] arr = { { {10,20},{30,40} },{ {50,60},{70,80} },{ {90,100},{100,120} } };

//		System.out.println(arr.length);// 3
//		System.out.println(arr[0].length);// 2
//		System.out.println(arr[0][0].length);// 3

//		arr[0][0][0] = 100;
//		arr[1][1][1] = 200;
//		arr[2][1][1] = 100;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				for (int k = 0; k < arr[i][j].length; k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

//		for (int[][] arr2 : arr) {
//			for (int[] arr1 : arr2) {
//				for (int a : arr1) {
//					System.out.print(a +"  ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}

	}

}
