package com.arrays;

public class TestArrDemo11 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		String[][] names = { { "kohli", "Rohit", "Dhoni" }, { "K L rahul", "Jadeja" },
				{ "Gill", "Abhishek", "Tilak" } };
		System.out.println(names.length);

		for (int i = 0; i < names.length; i++) {
			for (int j = 0; j < names[i].length; j++) {
				System.out.print(names[i][j] + " | ");
			}
			System.out.println();
		}

//		for (String name1[] : names) {
//			for (String name : name1) {
//				System.out.print(name + " | ");
//				
//			}
//			System.out.println("");
//		}

	}

}
