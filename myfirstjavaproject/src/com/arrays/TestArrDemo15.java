package com.arrays;

import java.util.Scanner;

public class TestArrDemo15 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of times to rotate : ");
		int r = sc.nextInt();

		rotationalArray(arr, r);

		System.out.println("After Rotation R to L: : ");
		for (int a : arr) {
			System.out.print(a + " ");
		}
	}

	static void rotationalArray(int[] arr, int r) {

		int s = 0;
		int e = arr.length - 1;
		if (r <= arr.length) {
			reverseArray(arr, s, e);
			reverseArray(arr, s, r - 1);
			reverseArray(arr, r, e);
		} else {
			System.err.println("Something went wrong !");
		}

	}

	static void reverseArray(int[] arr, int start, int end) {
		int temp = 0;// 1 2
		while (start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}

}
