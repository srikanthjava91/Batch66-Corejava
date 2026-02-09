package com.arrays;

import java.util.Scanner;

//Q) WAP to read the elements from Scanner and find prime numbers from an array ..? 
public class TestArrDemo5 {

	public static void main(String[] args) {

		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of an array : ");
		int size = sc.nextInt();// 0 1 2 3 4 ... n-1

		int[] numbers = new int[size];

		System.out.println("Read the elements from the console");

		for (int i = 0; i < size; i++) {
			numbers[i] = sc.nextInt();
		}

		System.out.println("Represent an array ");
//		for (int i = 0; i < size; i++) {
//			System.out.print(numbers[i] + " ");
//		}

		for (int n : numbers) {
			boolean status = true;

			if (n == 0 || n == 1) {
				status = false;
			}

			for (int j = 2; j <= n/2; j++) {
				if (n % j == 0) {
					status = false;
					break;
				}
			}
			if (status) {
				System.out.println(n);
			}
		}
	}
}
