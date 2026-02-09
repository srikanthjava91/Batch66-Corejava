package com.logicalstatements.loops;

//WAP to print 0 to 10 values..?
//WAP to print 0 to 10 even values..?
//WAP to print 10 to 00 values..?
//WAP to print 10 to 0 odd values..?
public class TestLpDemo1 {

	public static void main(String[] args) throws InterruptedException {

		for (int i = 0; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println("even : " + i);
			} else {
				System.out.println("odd : " + i);
			}
		}
		System.out.println();
		System.out.println();
		// logic for even numbers
		System.out.println("even numbers : ");
		for (int i = 2; i <= 10; i = i + 2) {
			System.out.print(i + " ");
		}

		System.out.println();
		for (int i = 2; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}

		System.out.println();
		for (int i = 10; i >= 0; i--) {
			System.out.print(i + " ");
		}

		System.out.println();
		// logic for odd numbers
		System.out.println("odd numbers : ");
		for (int i = 9; i >= 1; i = i - 2) {
			System.out.print(i + " ");
		}

		System.out.println();
		for (int i = 10; i >= 1; i--) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}
	}
}
