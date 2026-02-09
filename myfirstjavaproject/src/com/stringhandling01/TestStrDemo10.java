package com.stringhandling01;

public class TestStrDemo10 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		char[] ch = { 'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n' };
		String chCopy = String.copyValueOf(ch);
		System.out.println(chCopy);

		String[] names = { "Virat", "Rohit", "Jaiswal", "Rahul", "Ravindra Jadeja", "Dhoni", "Hardhik", "Harsdeep",
				"Aswin", "Bhumrah", "Siraj", "Gill", "Kuldeep" };
//		for (String name : names) {
//			if (name.toLowerCase().contains("ra")) {
//				System.out.println(name);
//			}
//		}

//		for (String name : names) {
//			if (name.toLowerCase().startsWith("ra")) {
//				System.out.println(name);
//			}
//		}

		for (String name : names) {
			if (name.toUpperCase().endsWith("EEP")) {
				System.out.println(name);
			}
		}

	}
}
