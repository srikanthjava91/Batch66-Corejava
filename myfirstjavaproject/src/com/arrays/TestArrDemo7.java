package com.arrays;

//Q) WAP to print array in Reverse order ..? 
public class TestArrDemo7 {

	public static void main(String[] args) {
		System.out.println("main method ");
		int[] arr = { 10, 20, 30, 40, 50, 60 };
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
