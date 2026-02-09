package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPDemo18 {

	public static void main(String[] args) {

		String yn = "";

		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number !!");
			int a = sc.nextInt();

			System.out.println("Enter bnumber !!");
			int b = sc.nextInt();

			System.out.println("Enter symbol like + - % * /  ");
			String symbol = sc.next();
			int result = 0;

			switch (symbol) {
			case "+" -> result = a + b;
			case "-" -> result = a - b;
			case "*" -> result = a * b;
			case "/" -> result = a / b;
			case "%" -> result = a % b;
			default -> System.out.println("invalid !");
			}

			System.out.println("Result : " + result);

			System.out.println("Do you want to continue click Y for Yes N for No ? ");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("Y"));

		System.out.println("You are exited from the main menu option ! ");
	}
}
