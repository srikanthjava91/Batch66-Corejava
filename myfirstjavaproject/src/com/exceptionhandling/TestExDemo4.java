package com.exceptionhandling;

public class TestExDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		int[] arr = new int[3];// 0 1 2

		try {
			arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
		} catch (Exception i) {
			System.err.println(i.toString());
		}

		for (int a : arr) {
			System.out.println(a);
		}
		System.out.println("main method ended !!");
	}

}
