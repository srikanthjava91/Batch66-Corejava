package com.logicalstatements;

import java.util.Scanner;

//nested Switch cases
public class TestLSDemo9 {

	public static void main(String[] args) {

		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Category ");
		String catg = sc.next();

		switch (catg) {
		case "fruits" -> {
			System.out.println("Enter a Fruit name ");
			String fruit = sc.next();

			switch (fruit) {
			case "app" -> System.out.println("Apple and the cost 50 rs");
			case "orn" -> System.out.println("Ornages and the cost is 20rs");
			case "bnn" -> System.out.println("Banana and the 12 pieces cost is 100 rs");
			default -> System.out.println("The entered fruit is out of stock !");
			}
		}
		case "veggies" -> {
			System.out.println("Enter a Vegetable name");
			String veg = sc.next();

			switch (veg) {
			case "tmt" -> System.out.println("Tomato and the 1kg ost is 50rs");
			case "ptt" -> System.out.println("Potato and the 1kg ost is 40rs");
			case "bnd" -> System.out.println("Bendies and the 1kg ost is 30rs");
			default -> System.out.println("The entered vegetable is out of stock ");
			}
		}

		}

//		double height = sc.nextDouble();
//		Cannot switch on a value of type double. 
//		Only convertible int values, strings or enum variables are permitted
//		switch(height) {
//		
//		}

	}

}
