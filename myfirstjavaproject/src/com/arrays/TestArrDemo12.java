package com.arrays;

import java.util.Arrays;

//Bubble Sort for Sorting 
public class TestArrDemo12 {

	public static void main(String[] args) {
		System.out.println("mian method started !!");
		int[] arr = { 3, 4, 5, 6 };
//		Arrays.sort(arr);
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			boolean status = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					status = true;
				}
			}

			if (!status) {
				break;
			}
		}

		for (int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println();
		System.out.println(arr[arr.length - 2]);
	}
}
