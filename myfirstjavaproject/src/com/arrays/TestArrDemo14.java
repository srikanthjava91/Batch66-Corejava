package com.arrays;

public class TestArrDemo14 {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
		reverseArray(arr, 0, arr.length - 1);

		System.out.println("After Reverse : ");
		for (int a : arr) {
			System.out.print(a + " ");
		}
	}

	// 1 2 3 4 5 6 7 8
	// 8 2 3 4 5 6 7 1
	// 8 7 3 4 5 6 2 1
	// 8 7 6 4 5 3 2 1
	// 8 7 6 5 4 3 2 1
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
