package com.stringhandling01;

import java.util.Scanner;

//WAP to print String in a Reverse order.?
//WAP to find the Given String is Palindrome or not ..? 

//Note : String is working based on index, where index starts from 0 
public class TestStrDemo6 {

	public static void main(String[] args) {
		System.out.println("main method strated");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.next();// Srikanth
		String rstr = "";

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			rstr = c + rstr;
		}

		System.out.println("The Reverse String of given String is : " + rstr);
		
		if(str.equalsIgnoreCase(rstr)) {
			System.out.println("The Given String is Palindrome ");
		}else {
			System.out.println("The Given String is not a Palindrome ");
		}
	}

}
