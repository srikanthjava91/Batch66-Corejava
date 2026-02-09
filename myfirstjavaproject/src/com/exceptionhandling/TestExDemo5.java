package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestExDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);

//		ArrayList<Integer> al = new ArrayList<>();
//		al.add(10);// 0
//		al.add(20);// 1
//		System.out.println(al.get(1));

//		try {
//			String s = "Srikanth";//0 1 2 3 4 5 6 7 
//			System.out.println(s.charAt(5));// n
//		} catch (StringIndexOutOfBoundsException e) {
//			System.err.println(e.getMessage());
//		}
		try {
			System.out.println("Enter your ID : ");
			int s = sc.nextInt();
			System.out.println("The given value is : " + s);
		} catch (InputMismatchException ie) {
			System.out.println(ie.getMessage());
		}

		System.out.println("main method ended !");

	}

}
