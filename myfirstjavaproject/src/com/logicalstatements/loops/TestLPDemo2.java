package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print factors of a given number..? 
//input is : number --> 10 
//output : Factors or Divisors --> 1 2 5 10 

//input is : number --> 9
//output : Factors or Divisors --> 1 3 9

//input : 28 
//output : 1 2 4 7 14 = 28 

//input :  6 
//output : 1 2 3 = 6

public class TestLPDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();// 10

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
		
	}

}
