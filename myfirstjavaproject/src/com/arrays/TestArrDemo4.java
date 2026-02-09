package com.arrays;

//WAP to find max & min number from given array ..? 
public class TestArrDemo4 {

	public static void main(String[] args) {
		int[] marks = { 92, 86, 74, 90, 89, 96 };
		int max = marks[0];// 92 96
		int min = marks[0];// 92 86 74
		for (int m : marks) {

			if (m > max) {
				max = m;
			} else if (m < min) {
				min = m;
			}

		}

		System.out.println("Maximum number from Given Array : " + max);
		System.out.println("Minimu number from Given Array : " + min);

	}

}
