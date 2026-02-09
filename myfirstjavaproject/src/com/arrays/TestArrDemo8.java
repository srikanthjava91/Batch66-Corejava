package com.arrays;

// WAP to combine two arrays and store it in one array .?
public class TestArrDemo8 {

	public static void main(String[] args) {

		int arr1[] = { 10, 20, 30 };
		int arr1Length = arr1.length;

		int arr2[] = { 40, 50, 60 };
		int arr2Length = arr2.length;

		int arr3[] = new int[arr1Length + arr2Length];

		for (int i = 0; i < arr1.length; i++) {
			arr3[i] = arr1[i];
		}

		for (int i = 0; i < arr2.length; i++) {
			arr3[arr1Length + i] = arr2[i];
		}

		System.out.println("Representing array3 elements !");
		for (int a : arr3) {
			System.out.print(a + " ");
		}

	}
}
