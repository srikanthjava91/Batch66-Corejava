package com.arrays;

//Selection Sorting 
public class TestArrDemo13 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		int[] arr = { 40, 9, 2, 1, 10, 15 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			int min = i;// 0 1 2 3
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}

		for (int i : arr) {
			System.out.print(i + " ");
		}
	}
}
