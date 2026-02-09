package com.arrays;

//WAP to print sum of all your 10th marks and find the avg of all the marks using arrays.
public class TestArrDemo3 {

	public static void main(String[] args) {

		double[] marks = { 92, 86, 74, 90, 89, 96 };// 0 1 2 3 4 5
		int sum = 0;
		double avg = 0;

		for (int i = 0; i < marks.length; i++) {
			sum += marks[i];
		}
		avg = sum / marks.length;
		System.out.println("sum of the Total marks : " + sum);
		System.out.println("Avg of the Total marks : " + avg);

//		int[] marks = {10};
//		System.out.println(marks);// Address of the object
//		System.out.println(marks.hashCode());
//		int x = 0x1dbd16a6;
//		System.out.println(x);//498931366

	}
}
