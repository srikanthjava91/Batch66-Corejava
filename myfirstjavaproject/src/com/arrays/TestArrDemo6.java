package com.arrays;

import java.util.Scanner;

public class TestArrDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter array size");
		int size = sc.nextInt();// 5

		int[] arr = new int[size];// 0 1 2 3 4

		System.out.println("Read the elements fro console !");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();//6 7 8 9 
		}

		System.out.println("Representing array ");
		for (int a : arr) {
			boolean primeCheck = true;

			for (int j = 2; j < a; j++) {
				if(a%j==0) {
					primeCheck = false;
					break;
				}
			}

			if (primeCheck) {
				System.out.println(a);
			}

		}

	}

}
