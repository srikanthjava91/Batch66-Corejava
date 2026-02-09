package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		try {
			System.out.println("in try ");
			int a = 100 / 2;// 50
			System.out.println("Hello***********");
			String s = "Srikanth";
			System.out.println(s.charAt(a));// n

		} catch (StringIndexOutOfBoundsException | ArithmeticException | NullPointerException e) {
			System.err.println("in catch of E : " + e.getMessage());
		}

//		try {
//			System.out.println("in try ");
//			int a = 100 / 2;//50
//			System.out.println("Hello***********");
//			String s = "Srikanth";
//			System.out.println(s.charAt(a));//n
//
//		} catch (StringIndexOutOfBoundsException se) {
//			System.err.println("in catch of SE : " + se.getMessage());
//		} catch (NullPointerException ne) {
//			System.err.println("in catch of NE : " + ne.getMessage());
//		} catch (ArithmeticException e) {
//			System.err.println("in catch of AE :  " + e.getMessage());
//		} catch (Exception e) {
//			System.err.println("in catch of E :  " + e.getMessage());
//		}

		System.out.println("main method ended !");
	}

}
